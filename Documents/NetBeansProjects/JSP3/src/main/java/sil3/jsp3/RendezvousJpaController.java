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
public class RendezvousJpaController implements Serializable {

    public RendezvousJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Rendezvous rendezvous) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Patient patientId = rendezvous.getPatientId();
            if (patientId != null) {
                patientId = em.getReference(patientId.getClass(), patientId.getId());
                rendezvous.setPatientId(patientId);
            }
            em.persist(rendezvous);
            if (patientId != null) {
                patientId.getRendezvousList().add(rendezvous);
                patientId = em.merge(patientId);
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

    public void edit(Rendezvous rendezvous) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Rendezvous persistentRendezvous = em.find(Rendezvous.class, rendezvous.getId());
            Patient patientIdOld = persistentRendezvous.getPatientId();
            Patient patientIdNew = rendezvous.getPatientId();
            if (patientIdNew != null) {
                patientIdNew = em.getReference(patientIdNew.getClass(), patientIdNew.getId());
                rendezvous.setPatientId(patientIdNew);
            }
            rendezvous = em.merge(rendezvous);
            if (patientIdOld != null && !patientIdOld.equals(patientIdNew)) {
                patientIdOld.getRendezvousList().remove(rendezvous);
                patientIdOld = em.merge(patientIdOld);
            }
            if (patientIdNew != null && !patientIdNew.equals(patientIdOld)) {
                patientIdNew.getRendezvousList().add(rendezvous);
                patientIdNew = em.merge(patientIdNew);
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
                Integer id = rendezvous.getId();
                if (findRendezvous(id) == null) {
                    throw new NonexistentEntityException("The rendezvous with id " + id + " no longer exists.");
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
            Rendezvous rendezvous;
            try {
                rendezvous = em.getReference(Rendezvous.class, id);
                rendezvous.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The rendezvous with id " + id + " no longer exists.", enfe);
            }
            Patient patientId = rendezvous.getPatientId();
            if (patientId != null) {
                patientId.getRendezvousList().remove(rendezvous);
                patientId = em.merge(patientId);
            }
            em.remove(rendezvous);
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

    public List<Rendezvous> findRendezvousEntities() {
        return findRendezvousEntities(true, -1, -1);
    }

    public List<Rendezvous> findRendezvousEntities(int maxResults, int firstResult) {
        return findRendezvousEntities(false, maxResults, firstResult);
    }

    private List<Rendezvous> findRendezvousEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Rendezvous.class));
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

    public Rendezvous findRendezvous(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Rendezvous.class, id);
        } finally {
            em.close();
        }
    }

    public int getRendezvousCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Rendezvous> rt = cq.from(Rendezvous.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
