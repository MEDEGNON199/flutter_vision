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
public class OrdonnanceJpaController implements Serializable {

    public OrdonnanceJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Ordonnance ordonnance) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Consultation consultationId = ordonnance.getConsultationId();
            if (consultationId != null) {
                consultationId = em.getReference(consultationId.getClass(), consultationId.getId());
                ordonnance.setConsultationId(consultationId);
            }
            em.persist(ordonnance);
            if (consultationId != null) {
                consultationId.getOrdonnanceList().add(ordonnance);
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

    public void edit(Ordonnance ordonnance) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Ordonnance persistentOrdonnance = em.find(Ordonnance.class, ordonnance.getId());
            Consultation consultationIdOld = persistentOrdonnance.getConsultationId();
            Consultation consultationIdNew = ordonnance.getConsultationId();
            if (consultationIdNew != null) {
                consultationIdNew = em.getReference(consultationIdNew.getClass(), consultationIdNew.getId());
                ordonnance.setConsultationId(consultationIdNew);
            }
            ordonnance = em.merge(ordonnance);
            if (consultationIdOld != null && !consultationIdOld.equals(consultationIdNew)) {
                consultationIdOld.getOrdonnanceList().remove(ordonnance);
                consultationIdOld = em.merge(consultationIdOld);
            }
            if (consultationIdNew != null && !consultationIdNew.equals(consultationIdOld)) {
                consultationIdNew.getOrdonnanceList().add(ordonnance);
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
                Integer id = ordonnance.getId();
                if (findOrdonnance(id) == null) {
                    throw new NonexistentEntityException("The ordonnance with id " + id + " no longer exists.");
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
            Ordonnance ordonnance;
            try {
                ordonnance = em.getReference(Ordonnance.class, id);
                ordonnance.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The ordonnance with id " + id + " no longer exists.", enfe);
            }
            Consultation consultationId = ordonnance.getConsultationId();
            if (consultationId != null) {
                consultationId.getOrdonnanceList().remove(ordonnance);
                consultationId = em.merge(consultationId);
            }
            em.remove(ordonnance);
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

    public List<Ordonnance> findOrdonnanceEntities() {
        return findOrdonnanceEntities(true, -1, -1);
    }

    public List<Ordonnance> findOrdonnanceEntities(int maxResults, int firstResult) {
        return findOrdonnanceEntities(false, maxResults, firstResult);
    }

    private List<Ordonnance> findOrdonnanceEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Ordonnance.class));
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

    public Ordonnance findOrdonnance(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Ordonnance.class, id);
        } finally {
            em.close();
        }
    }

    public int getOrdonnanceCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Ordonnance> rt = cq.from(Ordonnance.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
