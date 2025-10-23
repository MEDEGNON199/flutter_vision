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
import java.util.ArrayList;
import java.util.List;
import sil3.jsp3.exceptions.NonexistentEntityException;
import sil3.jsp3.exceptions.PreexistingEntityException;
import sil3.jsp3.exceptions.RollbackFailureException;

/**
 *
 * @author user
 */
public class MedecinsJpaController implements Serializable {

    public MedecinsJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Medecins medecins) throws PreexistingEntityException, RollbackFailureException, Exception {
        if (medecins.getPatientList() == null) {
            medecins.setPatientList(new ArrayList<Patient>());
        }
        if (medecins.getMedecinPatientList() == null) {
            medecins.setMedecinPatientList(new ArrayList<MedecinPatient>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            List<Patient> attachedPatientList = new ArrayList<Patient>();
            for (Patient patientListPatientToAttach : medecins.getPatientList()) {
                patientListPatientToAttach = em.getReference(patientListPatientToAttach.getClass(), patientListPatientToAttach.getId());
                attachedPatientList.add(patientListPatientToAttach);
            }
            medecins.setPatientList(attachedPatientList);
            List<MedecinPatient> attachedMedecinPatientList = new ArrayList<MedecinPatient>();
            for (MedecinPatient medecinPatientListMedecinPatientToAttach : medecins.getMedecinPatientList()) {
                medecinPatientListMedecinPatientToAttach = em.getReference(medecinPatientListMedecinPatientToAttach.getClass(), medecinPatientListMedecinPatientToAttach.getId());
                attachedMedecinPatientList.add(medecinPatientListMedecinPatientToAttach);
            }
            medecins.setMedecinPatientList(attachedMedecinPatientList);
            em.persist(medecins);
            for (Patient patientListPatient : medecins.getPatientList()) {
                Medecins oldMedecinIdOfPatientListPatient = patientListPatient.getMedecinId();
                patientListPatient.setMedecinId(medecins);
                patientListPatient = em.merge(patientListPatient);
                if (oldMedecinIdOfPatientListPatient != null) {
                    oldMedecinIdOfPatientListPatient.getPatientList().remove(patientListPatient);
                    oldMedecinIdOfPatientListPatient = em.merge(oldMedecinIdOfPatientListPatient);
                }
            }
            for (MedecinPatient medecinPatientListMedecinPatient : medecins.getMedecinPatientList()) {
                Medecins oldMedecinIdOfMedecinPatientListMedecinPatient = medecinPatientListMedecinPatient.getMedecinId();
                medecinPatientListMedecinPatient.setMedecinId(medecins);
                medecinPatientListMedecinPatient = em.merge(medecinPatientListMedecinPatient);
                if (oldMedecinIdOfMedecinPatientListMedecinPatient != null) {
                    oldMedecinIdOfMedecinPatientListMedecinPatient.getMedecinPatientList().remove(medecinPatientListMedecinPatient);
                    oldMedecinIdOfMedecinPatientListMedecinPatient = em.merge(oldMedecinIdOfMedecinPatientListMedecinPatient);
                }
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            if (findMedecins(medecins.getId()) != null) {
                throw new PreexistingEntityException("Medecins " + medecins + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Medecins medecins) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Medecins persistentMedecins = em.find(Medecins.class, medecins.getId());
            List<Patient> patientListOld = persistentMedecins.getPatientList();
            List<Patient> patientListNew = medecins.getPatientList();
            List<MedecinPatient> medecinPatientListOld = persistentMedecins.getMedecinPatientList();
            List<MedecinPatient> medecinPatientListNew = medecins.getMedecinPatientList();
            List<Patient> attachedPatientListNew = new ArrayList<Patient>();
            for (Patient patientListNewPatientToAttach : patientListNew) {
                patientListNewPatientToAttach = em.getReference(patientListNewPatientToAttach.getClass(), patientListNewPatientToAttach.getId());
                attachedPatientListNew.add(patientListNewPatientToAttach);
            }
            patientListNew = attachedPatientListNew;
            medecins.setPatientList(patientListNew);
            List<MedecinPatient> attachedMedecinPatientListNew = new ArrayList<MedecinPatient>();
            for (MedecinPatient medecinPatientListNewMedecinPatientToAttach : medecinPatientListNew) {
                medecinPatientListNewMedecinPatientToAttach = em.getReference(medecinPatientListNewMedecinPatientToAttach.getClass(), medecinPatientListNewMedecinPatientToAttach.getId());
                attachedMedecinPatientListNew.add(medecinPatientListNewMedecinPatientToAttach);
            }
            medecinPatientListNew = attachedMedecinPatientListNew;
            medecins.setMedecinPatientList(medecinPatientListNew);
            medecins = em.merge(medecins);
            for (Patient patientListOldPatient : patientListOld) {
                if (!patientListNew.contains(patientListOldPatient)) {
                    patientListOldPatient.setMedecinId(null);
                    patientListOldPatient = em.merge(patientListOldPatient);
                }
            }
            for (Patient patientListNewPatient : patientListNew) {
                if (!patientListOld.contains(patientListNewPatient)) {
                    Medecins oldMedecinIdOfPatientListNewPatient = patientListNewPatient.getMedecinId();
                    patientListNewPatient.setMedecinId(medecins);
                    patientListNewPatient = em.merge(patientListNewPatient);
                    if (oldMedecinIdOfPatientListNewPatient != null && !oldMedecinIdOfPatientListNewPatient.equals(medecins)) {
                        oldMedecinIdOfPatientListNewPatient.getPatientList().remove(patientListNewPatient);
                        oldMedecinIdOfPatientListNewPatient = em.merge(oldMedecinIdOfPatientListNewPatient);
                    }
                }
            }
            for (MedecinPatient medecinPatientListOldMedecinPatient : medecinPatientListOld) {
                if (!medecinPatientListNew.contains(medecinPatientListOldMedecinPatient)) {
                    medecinPatientListOldMedecinPatient.setMedecinId(null);
                    medecinPatientListOldMedecinPatient = em.merge(medecinPatientListOldMedecinPatient);
                }
            }
            for (MedecinPatient medecinPatientListNewMedecinPatient : medecinPatientListNew) {
                if (!medecinPatientListOld.contains(medecinPatientListNewMedecinPatient)) {
                    Medecins oldMedecinIdOfMedecinPatientListNewMedecinPatient = medecinPatientListNewMedecinPatient.getMedecinId();
                    medecinPatientListNewMedecinPatient.setMedecinId(medecins);
                    medecinPatientListNewMedecinPatient = em.merge(medecinPatientListNewMedecinPatient);
                    if (oldMedecinIdOfMedecinPatientListNewMedecinPatient != null && !oldMedecinIdOfMedecinPatientListNewMedecinPatient.equals(medecins)) {
                        oldMedecinIdOfMedecinPatientListNewMedecinPatient.getMedecinPatientList().remove(medecinPatientListNewMedecinPatient);
                        oldMedecinIdOfMedecinPatientListNewMedecinPatient = em.merge(oldMedecinIdOfMedecinPatientListNewMedecinPatient);
                    }
                }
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
                Integer id = medecins.getId();
                if (findMedecins(id) == null) {
                    throw new NonexistentEntityException("The medecins with id " + id + " no longer exists.");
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
            Medecins medecins;
            try {
                medecins = em.getReference(Medecins.class, id);
                medecins.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The medecins with id " + id + " no longer exists.", enfe);
            }
            List<Patient> patientList = medecins.getPatientList();
            for (Patient patientListPatient : patientList) {
                patientListPatient.setMedecinId(null);
                patientListPatient = em.merge(patientListPatient);
            }
            List<MedecinPatient> medecinPatientList = medecins.getMedecinPatientList();
            for (MedecinPatient medecinPatientListMedecinPatient : medecinPatientList) {
                medecinPatientListMedecinPatient.setMedecinId(null);
                medecinPatientListMedecinPatient = em.merge(medecinPatientListMedecinPatient);
            }
            em.remove(medecins);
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

    public List<Medecins> findMedecinsEntities() {
        return findMedecinsEntities(true, -1, -1);
    }

    public List<Medecins> findMedecinsEntities(int maxResults, int firstResult) {
        return findMedecinsEntities(false, maxResults, firstResult);
    }

    private List<Medecins> findMedecinsEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Medecins.class));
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

    public Medecins findMedecins(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Medecins.class, id);
        } finally {
            em.close();
        }
    }

    public int getMedecinsCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Medecins> rt = cq.from(Medecins.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
