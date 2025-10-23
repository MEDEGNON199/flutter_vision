/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sil3.jsp3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.UserTransaction;
import java.util.List;
import sil3.jsp3.exceptions.NonexistentEntityException;
import sil3.jsp3.exceptions.RollbackFailureException;

/**
 *
 * @author user
 */
public class TraitementJpaController implements Serializable {

    public TraitementJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Traitement traitement) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Consultation consultationId = traitement.getConsultationId();
            if (consultationId != null) {
                consultationId = em.getReference(consultationId.getClass(), consultationId.getId());
                traitement.setConsultationId(consultationId);
            }
            em.persist(traitement);
            if (consultationId != null) {
                consultationId.getTraitementList().add(traitement);
                consultationId = em.merge(consultationId);
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Traitement traitement) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Traitement persistentTraitement = em.find(Traitement.class, traitement.getId());
            Consultation consultationIdOld = persistentTraitement.getConsultationId();
            Consultation consultationIdNew = traitement.getConsultationId();
            if (consultationIdNew != null) {
                consultationIdNew = em.getReference(consultationIdNew.getClass(), consultationIdNew.getId());
                traitement.setConsultationId(consultationIdNew);
            }
            traitement = em.merge(traitement);
            if (consultationIdOld != null && !consultationIdOld.equals(consultationIdNew)) {
                consultationIdOld.getTraitementList().remove(traitement);
                consultationIdOld = em.merge(consultationIdOld);
            }
            if (consultationIdNew != null && !consultationIdNew.equals(consultationIdOld)) {
                consultationIdNew.getTraitementList().add(traitement);
                consultationIdNew = em.merge(consultationIdNew);
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = traitement.getId();
                if (findTraitement(id) == null) {
                    throw new NonexistentEntityException("The traitement with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Traitement traitement;
            try {
                traitement = em.getReference(Traitement.class, id);
                traitement.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The traitement with id " + id + " no longer exists.", enfe);
            }
            Consultation consultationId = traitement.getConsultationId();
            if (consultationId != null) {
                consultationId.getTraitementList().remove(traitement);
                consultationId = em.merge(consultationId);
            }
            em.remove(traitement);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Traitement> findTraitementEntities() {
        return findTraitementEntities(true, -1, -1);
    }

    public List<Traitement> findTraitementEntities(int maxResults, int firstResult) {
        return findTraitementEntities(false, maxResults, firstResult);
    }

    private List<Traitement> findTraitementEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Traitement.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Traitement findTraitement(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Traitement.class, id);
        } finally {
            em.close();
        }
    }

    public int getTraitementCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Traitement> rt = cq.from(Traitement.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
