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
import sil3.jsp3.exceptions.RollbackFailureException;

/**
 *
 * @author user
 */
public class PatientJpaController implements Serializable {

    public PatientJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Patient patient) throws RollbackFailureException, Exception {
        if (patient.getMedecinPatientList() == null) {
            patient.setMedecinPatientList(new ArrayList<MedecinPatient>());
        }
        if (patient.getRendezvousList() == null) {
            patient.setRendezvousList(new ArrayList<Rendezvous>());
        }
        if (patient.getConsultationList() == null) {
            patient.setConsultationList(new ArrayList<Consultation>());
        }
        if (patient.getHospitalisationList() == null) {
            patient.setHospitalisationList(new ArrayList<Hospitalisation>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Medecins medecinId = patient.getMedecinId();
            if (medecinId != null) {
                medecinId = em.getReference(medecinId.getClass(), medecinId.getId());
                patient.setMedecinId(medecinId);
            }
            List<MedecinPatient> attachedMedecinPatientList = new ArrayList<MedecinPatient>();
            for (MedecinPatient medecinPatientListMedecinPatientToAttach : patient.getMedecinPatientList()) {
                medecinPatientListMedecinPatientToAttach = em.getReference(medecinPatientListMedecinPatientToAttach.getClass(), medecinPatientListMedecinPatientToAttach.getId());
                attachedMedecinPatientList.add(medecinPatientListMedecinPatientToAttach);
            }
            patient.setMedecinPatientList(attachedMedecinPatientList);
            List<Rendezvous> attachedRendezvousList = new ArrayList<Rendezvous>();
            for (Rendezvous rendezvousListRendezvousToAttach : patient.getRendezvousList()) {
                rendezvousListRendezvousToAttach = em.getReference(rendezvousListRendezvousToAttach.getClass(), rendezvousListRendezvousToAttach.getId());
                attachedRendezvousList.add(rendezvousListRendezvousToAttach);
            }
            patient.setRendezvousList(attachedRendezvousList);
            List<Consultation> attachedConsultationList = new ArrayList<Consultation>();
            for (Consultation consultationListConsultationToAttach : patient.getConsultationList()) {
                consultationListConsultationToAttach = em.getReference(consultationListConsultationToAttach.getClass(), consultationListConsultationToAttach.getId());
                attachedConsultationList.add(consultationListConsultationToAttach);
            }
            patient.setConsultationList(attachedConsultationList);
            List<Hospitalisation> attachedHospitalisationList = new ArrayList<Hospitalisation>();
            for (Hospitalisation hospitalisationListHospitalisationToAttach : patient.getHospitalisationList()) {
                hospitalisationListHospitalisationToAttach = em.getReference(hospitalisationListHospitalisationToAttach.getClass(), hospitalisationListHospitalisationToAttach.getId());
                attachedHospitalisationList.add(hospitalisationListHospitalisationToAttach);
            }
            patient.setHospitalisationList(attachedHospitalisationList);
            em.persist(patient);
            if (medecinId != null) {
                medecinId.getPatientList().add(patient);
                medecinId = em.merge(medecinId);
            }
            for (MedecinPatient medecinPatientListMedecinPatient : patient.getMedecinPatientList()) {
                Patient oldPatientIdOfMedecinPatientListMedecinPatient = medecinPatientListMedecinPatient.getPatientId();
                medecinPatientListMedecinPatient.setPatientId(patient);
                medecinPatientListMedecinPatient = em.merge(medecinPatientListMedecinPatient);
                if (oldPatientIdOfMedecinPatientListMedecinPatient != null) {
                    oldPatientIdOfMedecinPatientListMedecinPatient.getMedecinPatientList().remove(medecinPatientListMedecinPatient);
                    oldPatientIdOfMedecinPatientListMedecinPatient = em.merge(oldPatientIdOfMedecinPatientListMedecinPatient);
                }
            }
            for (Rendezvous rendezvousListRendezvous : patient.getRendezvousList()) {
                Patient oldPatientIdOfRendezvousListRendezvous = rendezvousListRendezvous.getPatientId();
                rendezvousListRendezvous.setPatientId(patient);
                rendezvousListRendezvous = em.merge(rendezvousListRendezvous);
                if (oldPatientIdOfRendezvousListRendezvous != null) {
                    oldPatientIdOfRendezvousListRendezvous.getRendezvousList().remove(rendezvousListRendezvous);
                    oldPatientIdOfRendezvousListRendezvous = em.merge(oldPatientIdOfRendezvousListRendezvous);
                }
            }
            for (Consultation consultationListConsultation : patient.getConsultationList()) {
                Patient oldPatientIdOfConsultationListConsultation = consultationListConsultation.getPatientId();
                consultationListConsultation.setPatientId(patient);
                consultationListConsultation = em.merge(consultationListConsultation);
                if (oldPatientIdOfConsultationListConsultation != null) {
                    oldPatientIdOfConsultationListConsultation.getConsultationList().remove(consultationListConsultation);
                    oldPatientIdOfConsultationListConsultation = em.merge(oldPatientIdOfConsultationListConsultation);
                }
            }
            for (Hospitalisation hospitalisationListHospitalisation : patient.getHospitalisationList()) {
                Patient oldPatientIdOfHospitalisationListHospitalisation = hospitalisationListHospitalisation.getPatientId();
                hospitalisationListHospitalisation.setPatientId(patient);
                hospitalisationListHospitalisation = em.merge(hospitalisationListHospitalisation);
                if (oldPatientIdOfHospitalisationListHospitalisation != null) {
                    oldPatientIdOfHospitalisationListHospitalisation.getHospitalisationList().remove(hospitalisationListHospitalisation);
                    oldPatientIdOfHospitalisationListHospitalisation = em.merge(oldPatientIdOfHospitalisationListHospitalisation);
                }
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

    public void edit(Patient patient) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Patient persistentPatient = em.find(Patient.class, patient.getId());
            Medecins medecinIdOld = persistentPatient.getMedecinId();
            Medecins medecinIdNew = patient.getMedecinId();
            List<MedecinPatient> medecinPatientListOld = persistentPatient.getMedecinPatientList();
            List<MedecinPatient> medecinPatientListNew = patient.getMedecinPatientList();
            List<Rendezvous> rendezvousListOld = persistentPatient.getRendezvousList();
            List<Rendezvous> rendezvousListNew = patient.getRendezvousList();
            List<Consultation> consultationListOld = persistentPatient.getConsultationList();
            List<Consultation> consultationListNew = patient.getConsultationList();
            List<Hospitalisation> hospitalisationListOld = persistentPatient.getHospitalisationList();
            List<Hospitalisation> hospitalisationListNew = patient.getHospitalisationList();
            if (medecinIdNew != null) {
                medecinIdNew = em.getReference(medecinIdNew.getClass(), medecinIdNew.getId());
                patient.setMedecinId(medecinIdNew);
            }
            List<MedecinPatient> attachedMedecinPatientListNew = new ArrayList<MedecinPatient>();
            for (MedecinPatient medecinPatientListNewMedecinPatientToAttach : medecinPatientListNew) {
                medecinPatientListNewMedecinPatientToAttach = em.getReference(medecinPatientListNewMedecinPatientToAttach.getClass(), medecinPatientListNewMedecinPatientToAttach.getId());
                attachedMedecinPatientListNew.add(medecinPatientListNewMedecinPatientToAttach);
            }
            medecinPatientListNew = attachedMedecinPatientListNew;
            patient.setMedecinPatientList(medecinPatientListNew);
            List<Rendezvous> attachedRendezvousListNew = new ArrayList<Rendezvous>();
            for (Rendezvous rendezvousListNewRendezvousToAttach : rendezvousListNew) {
                rendezvousListNewRendezvousToAttach = em.getReference(rendezvousListNewRendezvousToAttach.getClass(), rendezvousListNewRendezvousToAttach.getId());
                attachedRendezvousListNew.add(rendezvousListNewRendezvousToAttach);
            }
            rendezvousListNew = attachedRendezvousListNew;
            patient.setRendezvousList(rendezvousListNew);
            List<Consultation> attachedConsultationListNew = new ArrayList<Consultation>();
            for (Consultation consultationListNewConsultationToAttach : consultationListNew) {
                consultationListNewConsultationToAttach = em.getReference(consultationListNewConsultationToAttach.getClass(), consultationListNewConsultationToAttach.getId());
                attachedConsultationListNew.add(consultationListNewConsultationToAttach);
            }
            consultationListNew = attachedConsultationListNew;
            patient.setConsultationList(consultationListNew);
            List<Hospitalisation> attachedHospitalisationListNew = new ArrayList<Hospitalisation>();
            for (Hospitalisation hospitalisationListNewHospitalisationToAttach : hospitalisationListNew) {
                hospitalisationListNewHospitalisationToAttach = em.getReference(hospitalisationListNewHospitalisationToAttach.getClass(), hospitalisationListNewHospitalisationToAttach.getId());
                attachedHospitalisationListNew.add(hospitalisationListNewHospitalisationToAttach);
            }
            hospitalisationListNew = attachedHospitalisationListNew;
            patient.setHospitalisationList(hospitalisationListNew);
            patient = em.merge(patient);
            if (medecinIdOld != null && !medecinIdOld.equals(medecinIdNew)) {
                medecinIdOld.getPatientList().remove(patient);
                medecinIdOld = em.merge(medecinIdOld);
            }
            if (medecinIdNew != null && !medecinIdNew.equals(medecinIdOld)) {
                medecinIdNew.getPatientList().add(patient);
                medecinIdNew = em.merge(medecinIdNew);
            }
            for (MedecinPatient medecinPatientListOldMedecinPatient : medecinPatientListOld) {
                if (!medecinPatientListNew.contains(medecinPatientListOldMedecinPatient)) {
                    medecinPatientListOldMedecinPatient.setPatientId(null);
                    medecinPatientListOldMedecinPatient = em.merge(medecinPatientListOldMedecinPatient);
                }
            }
            for (MedecinPatient medecinPatientListNewMedecinPatient : medecinPatientListNew) {
                if (!medecinPatientListOld.contains(medecinPatientListNewMedecinPatient)) {
                    Patient oldPatientIdOfMedecinPatientListNewMedecinPatient = medecinPatientListNewMedecinPatient.getPatientId();
                    medecinPatientListNewMedecinPatient.setPatientId(patient);
                    medecinPatientListNewMedecinPatient = em.merge(medecinPatientListNewMedecinPatient);
                    if (oldPatientIdOfMedecinPatientListNewMedecinPatient != null && !oldPatientIdOfMedecinPatientListNewMedecinPatient.equals(patient)) {
                        oldPatientIdOfMedecinPatientListNewMedecinPatient.getMedecinPatientList().remove(medecinPatientListNewMedecinPatient);
                        oldPatientIdOfMedecinPatientListNewMedecinPatient = em.merge(oldPatientIdOfMedecinPatientListNewMedecinPatient);
                    }
                }
            }
            for (Rendezvous rendezvousListOldRendezvous : rendezvousListOld) {
                if (!rendezvousListNew.contains(rendezvousListOldRendezvous)) {
                    rendezvousListOldRendezvous.setPatientId(null);
                    rendezvousListOldRendezvous = em.merge(rendezvousListOldRendezvous);
                }
            }
            for (Rendezvous rendezvousListNewRendezvous : rendezvousListNew) {
                if (!rendezvousListOld.contains(rendezvousListNewRendezvous)) {
                    Patient oldPatientIdOfRendezvousListNewRendezvous = rendezvousListNewRendezvous.getPatientId();
                    rendezvousListNewRendezvous.setPatientId(patient);
                    rendezvousListNewRendezvous = em.merge(rendezvousListNewRendezvous);
                    if (oldPatientIdOfRendezvousListNewRendezvous != null && !oldPatientIdOfRendezvousListNewRendezvous.equals(patient)) {
                        oldPatientIdOfRendezvousListNewRendezvous.getRendezvousList().remove(rendezvousListNewRendezvous);
                        oldPatientIdOfRendezvousListNewRendezvous = em.merge(oldPatientIdOfRendezvousListNewRendezvous);
                    }
                }
            }
            for (Consultation consultationListOldConsultation : consultationListOld) {
                if (!consultationListNew.contains(consultationListOldConsultation)) {
                    consultationListOldConsultation.setPatientId(null);
                    consultationListOldConsultation = em.merge(consultationListOldConsultation);
                }
            }
            for (Consultation consultationListNewConsultation : consultationListNew) {
                if (!consultationListOld.contains(consultationListNewConsultation)) {
                    Patient oldPatientIdOfConsultationListNewConsultation = consultationListNewConsultation.getPatientId();
                    consultationListNewConsultation.setPatientId(patient);
                    consultationListNewConsultation = em.merge(consultationListNewConsultation);
                    if (oldPatientIdOfConsultationListNewConsultation != null && !oldPatientIdOfConsultationListNewConsultation.equals(patient)) {
                        oldPatientIdOfConsultationListNewConsultation.getConsultationList().remove(consultationListNewConsultation);
                        oldPatientIdOfConsultationListNewConsultation = em.merge(oldPatientIdOfConsultationListNewConsultation);
                    }
                }
            }
            for (Hospitalisation hospitalisationListOldHospitalisation : hospitalisationListOld) {
                if (!hospitalisationListNew.contains(hospitalisationListOldHospitalisation)) {
                    hospitalisationListOldHospitalisation.setPatientId(null);
                    hospitalisationListOldHospitalisation = em.merge(hospitalisationListOldHospitalisation);
                }
            }
            for (Hospitalisation hospitalisationListNewHospitalisation : hospitalisationListNew) {
                if (!hospitalisationListOld.contains(hospitalisationListNewHospitalisation)) {
                    Patient oldPatientIdOfHospitalisationListNewHospitalisation = hospitalisationListNewHospitalisation.getPatientId();
                    hospitalisationListNewHospitalisation.setPatientId(patient);
                    hospitalisationListNewHospitalisation = em.merge(hospitalisationListNewHospitalisation);
                    if (oldPatientIdOfHospitalisationListNewHospitalisation != null && !oldPatientIdOfHospitalisationListNewHospitalisation.equals(patient)) {
                        oldPatientIdOfHospitalisationListNewHospitalisation.getHospitalisationList().remove(hospitalisationListNewHospitalisation);
                        oldPatientIdOfHospitalisationListNewHospitalisation = em.merge(oldPatientIdOfHospitalisationListNewHospitalisation);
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
                Integer id = patient.getId();
                if (findPatient(id) == null) {
                    throw new NonexistentEntityException("The patient with id " + id + " no longer exists.");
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
            Patient patient;
            try {
                patient = em.getReference(Patient.class, id);
                patient.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The patient with id " + id + " no longer exists.", enfe);
            }
            Medecins medecinId = patient.getMedecinId();
            if (medecinId != null) {
                medecinId.getPatientList().remove(patient);
                medecinId = em.merge(medecinId);
            }
            List<MedecinPatient> medecinPatientList = patient.getMedecinPatientList();
            for (MedecinPatient medecinPatientListMedecinPatient : medecinPatientList) {
                medecinPatientListMedecinPatient.setPatientId(null);
                medecinPatientListMedecinPatient = em.merge(medecinPatientListMedecinPatient);
            }
            List<Rendezvous> rendezvousList = patient.getRendezvousList();
            for (Rendezvous rendezvousListRendezvous : rendezvousList) {
                rendezvousListRendezvous.setPatientId(null);
                rendezvousListRendezvous = em.merge(rendezvousListRendezvous);
            }
            List<Consultation> consultationList = patient.getConsultationList();
            for (Consultation consultationListConsultation : consultationList) {
                consultationListConsultation.setPatientId(null);
                consultationListConsultation = em.merge(consultationListConsultation);
            }
            List<Hospitalisation> hospitalisationList = patient.getHospitalisationList();
            for (Hospitalisation hospitalisationListHospitalisation : hospitalisationList) {
                hospitalisationListHospitalisation.setPatientId(null);
                hospitalisationListHospitalisation = em.merge(hospitalisationListHospitalisation);
            }
            em.remove(patient);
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

    public List<Patient> findPatientEntities() {
        return findPatientEntities(true, -1, -1);
    }

    public List<Patient> findPatientEntities(int maxResults, int firstResult) {
        return findPatientEntities(false, maxResults, firstResult);
    }

    private List<Patient> findPatientEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Patient.class));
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

    public Patient findPatient(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Patient.class, id);
        } finally {
            em.close();
        }
    }

    public int getPatientCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Patient> rt = cq.from(Patient.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
