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
import sil3.jsp3.exceptions.PreexistingEntityException;
import sil3.jsp3.exceptions.RollbackFailureException;

/**
 *
 * @author user
 */
public class MedecinPatientJpaController implements Serializable {

    public MedecinPatientJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(MedecinPatient medecinPatient) throws PreexistingEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Medecins medecinId = medecinPatient.getMedecinId();
            if (medecinId != null) {
                medecinId = em.getReference(medecinId.getClass(), medecinId.getId());
                medecinPatient.setMedecinId(medecinId);
            }
            Patient patientId = medecinPatient.getPatientId();
            if (patientId != null) {
                patientId = em.getReference(patientId.getClass(), patientId.getId());
                medecinPatient.setPatientId(patientId);
            }
            em.persist(medecinPatient);
            if (medecinId != null) {
                medecinId.getMedecinPatientList().add(medecinPatient);
                medecinId = em.merge(medecinId);
            }
            if (patientId != null) {
                patientId.getMedecinPatientList().add(medecinPatient);
                patientId = em.merge(patientId);
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            if (findMedecinPatient(medecinPatient.getId()) != null) {
                throw new PreexistingEntityException("MedecinPatient " + medecinPatient + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(MedecinPatient medecinPatient) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            MedecinPatient persistentMedecinPatient = em.find(MedecinPatient.class, medecinPatient.getId());
            Medecins medecinIdOld = persistentMedecinPatient.getMedecinId();
            Medecins medecinIdNew = medecinPatient.getMedecinId();
            Patient patientIdOld = persistentMedecinPatient.getPatientId();
            Patient patientIdNew = medecinPatient.getPatientId();
            if (medecinIdNew != null) {
                medecinIdNew = em.getReference(medecinIdNew.getClass(), medecinIdNew.getId());
                medecinPatient.setMedecinId(medecinIdNew);
            }
            if (patientIdNew != null) {
                patientIdNew = em.getReference(patientIdNew.getClass(), patientIdNew.getId());
                medecinPatient.setPatientId(patientIdNew);
            }
            medecinPatient = em.merge(medecinPatient);
            if (medecinIdOld != null && !medecinIdOld.equals(medecinIdNew)) {
                medecinIdOld.getMedecinPatientList().remove(medecinPatient);
                medecinIdOld = em.merge(medecinIdOld);
            }
            if (medecinIdNew != null && !medecinIdNew.equals(medecinIdOld)) {
                medecinIdNew.getMedecinPatientList().add(medecinPatient);
                medecinIdNew = em.merge(medecinIdNew);
            }
            if (patientIdOld != null && !patientIdOld.equals(patientIdNew)) {
                patientIdOld.getMedecinPatientList().remove(medecinPatient);
                patientIdOld = em.merge(patientIdOld);
            }
            if (patientIdNew != null && !patientIdNew.equals(patientIdOld)) {
                patientIdNew.getMedecinPatientList().add(medecinPatient);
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
                Integer id = medecinPatient.getId();
                if (findMedecinPatient(id) == null) {
                    throw new NonexistentEntityException("The medecinPatient with id " + id + " no longer exists.");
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
            MedecinPatient medecinPatient;
            try {
                medecinPatient = em.getReference(MedecinPatient.class, id);
                medecinPatient.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The medecinPatient with id " + id + " no longer exists.", enfe);
            }
            Medecins medecinId = medecinPatient.getMedecinId();
            if (medecinId != null) {
                medecinId.getMedecinPatientList().remove(medecinPatient);
                medecinId = em.merge(medecinId);
            }
            Patient patientId = medecinPatient.getPatientId();
            if (patientId != null) {
                patientId.getMedecinPatientList().remove(medecinPatient);
                patientId = em.merge(patientId);
            }
            em.remove(medecinPatient);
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

    public List<MedecinPatient> findMedecinPatientEntities() {
        return findMedecinPatientEntities(true, -1, -1);
    }

    public List<MedecinPatient> findMedecinPatientEntities(int maxResults, int firstResult) {
        return findMedecinPatientEntities(false, maxResults, firstResult);
    }

    private List<MedecinPatient> findMedecinPatientEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(MedecinPatient.class));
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

    public MedecinPatient findMedecinPatient(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(MedecinPatient.class, id);
        } finally {
            em.close();
        }
    }

    public int getMedecinPatientCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<MedecinPatient> rt = cq.from(MedecinPatient.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
