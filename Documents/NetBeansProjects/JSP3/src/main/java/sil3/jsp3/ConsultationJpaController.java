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
public class ConsultationJpaController implements Serializable {

    public ConsultationJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Consultation consultation) throws RollbackFailureException, Exception {
        if (consultation.getTraitementList() == null) {
            consultation.setTraitementList(new ArrayList<Traitement>());
        }
        if (consultation.getOrdonnanceList() == null) {
            consultation.setOrdonnanceList(new ArrayList<Ordonnance>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Patient patientId = consultation.getPatientId();
            if (patientId != null) {
                patientId = em.getReference(patientId.getClass(), patientId.getId());
                consultation.setPatientId(patientId);
            }
            List<Traitement> attachedTraitementList = new ArrayList<Traitement>();
            for (Traitement traitementListTraitementToAttach : consultation.getTraitementList()) {
                traitementListTraitementToAttach = em.getReference(traitementListTraitementToAttach.getClass(), traitementListTraitementToAttach.getId());
                attachedTraitementList.add(traitementListTraitementToAttach);
            }
            consultation.setTraitementList(attachedTraitementList);
            List<Ordonnance> attachedOrdonnanceList = new ArrayList<Ordonnance>();
            for (Ordonnance ordonnanceListOrdonnanceToAttach : consultation.getOrdonnanceList()) {
                ordonnanceListOrdonnanceToAttach = em.getReference(ordonnanceListOrdonnanceToAttach.getClass(), ordonnanceListOrdonnanceToAttach.getId());
                attachedOrdonnanceList.add(ordonnanceListOrdonnanceToAttach);
            }
            consultation.setOrdonnanceList(attachedOrdonnanceList);
            em.persist(consultation);
            if (patientId != null) {
                patientId.getConsultationList().add(consultation);
                patientId = em.merge(patientId);
            }
            for (Traitement traitementListTraitement : consultation.getTraitementList()) {
                Consultation oldConsultationIdOfTraitementListTraitement = traitementListTraitement.getConsultationId();
                traitementListTraitement.setConsultationId(consultation);
                traitementListTraitement = em.merge(traitementListTraitement);
                if (oldConsultationIdOfTraitementListTraitement != null) {
                    oldConsultationIdOfTraitementListTraitement.getTraitementList().remove(traitementListTraitement);
                    oldConsultationIdOfTraitementListTraitement = em.merge(oldConsultationIdOfTraitementListTraitement);
                }
            }
            for (Ordonnance ordonnanceListOrdonnance : consultation.getOrdonnanceList()) {
                Consultation oldConsultationIdOfOrdonnanceListOrdonnance = ordonnanceListOrdonnance.getConsultationId();
                ordonnanceListOrdonnance.setConsultationId(consultation);
                ordonnanceListOrdonnance = em.merge(ordonnanceListOrdonnance);
                if (oldConsultationIdOfOrdonnanceListOrdonnance != null) {
                    oldConsultationIdOfOrdonnanceListOrdonnance.getOrdonnanceList().remove(ordonnanceListOrdonnance);
                    oldConsultationIdOfOrdonnanceListOrdonnance = em.merge(oldConsultationIdOfOrdonnanceListOrdonnance);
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

    public void edit(Consultation consultation) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Consultation persistentConsultation = em.find(Consultation.class, consultation.getId());
            Patient patientIdOld = persistentConsultation.getPatientId();
            Patient patientIdNew = consultation.getPatientId();
            List<Traitement> traitementListOld = persistentConsultation.getTraitementList();
            List<Traitement> traitementListNew = consultation.getTraitementList();
            List<Ordonnance> ordonnanceListOld = persistentConsultation.getOrdonnanceList();
            List<Ordonnance> ordonnanceListNew = consultation.getOrdonnanceList();
            if (patientIdNew != null) {
                patientIdNew = em.getReference(patientIdNew.getClass(), patientIdNew.getId());
                consultation.setPatientId(patientIdNew);
            }
            List<Traitement> attachedTraitementListNew = new ArrayList<Traitement>();
            for (Traitement traitementListNewTraitementToAttach : traitementListNew) {
                traitementListNewTraitementToAttach = em.getReference(traitementListNewTraitementToAttach.getClass(), traitementListNewTraitementToAttach.getId());
                attachedTraitementListNew.add(traitementListNewTraitementToAttach);
            }
            traitementListNew = attachedTraitementListNew;
            consultation.setTraitementList(traitementListNew);
            List<Ordonnance> attachedOrdonnanceListNew = new ArrayList<Ordonnance>();
            for (Ordonnance ordonnanceListNewOrdonnanceToAttach : ordonnanceListNew) {
                ordonnanceListNewOrdonnanceToAttach = em.getReference(ordonnanceListNewOrdonnanceToAttach.getClass(), ordonnanceListNewOrdonnanceToAttach.getId());
                attachedOrdonnanceListNew.add(ordonnanceListNewOrdonnanceToAttach);
            }
            ordonnanceListNew = attachedOrdonnanceListNew;
            consultation.setOrdonnanceList(ordonnanceListNew);
            consultation = em.merge(consultation);
            if (patientIdOld != null && !patientIdOld.equals(patientIdNew)) {
                patientIdOld.getConsultationList().remove(consultation);
                patientIdOld = em.merge(patientIdOld);
            }
            if (patientIdNew != null && !patientIdNew.equals(patientIdOld)) {
                patientIdNew.getConsultationList().add(consultation);
                patientIdNew = em.merge(patientIdNew);
            }
            for (Traitement traitementListOldTraitement : traitementListOld) {
                if (!traitementListNew.contains(traitementListOldTraitement)) {
                    traitementListOldTraitement.setConsultationId(null);
                    traitementListOldTraitement = em.merge(traitementListOldTraitement);
                }
            }
            for (Traitement traitementListNewTraitement : traitementListNew) {
                if (!traitementListOld.contains(traitementListNewTraitement)) {
                    Consultation oldConsultationIdOfTraitementListNewTraitement = traitementListNewTraitement.getConsultationId();
                    traitementListNewTraitement.setConsultationId(consultation);
                    traitementListNewTraitement = em.merge(traitementListNewTraitement);
                    if (oldConsultationIdOfTraitementListNewTraitement != null && !oldConsultationIdOfTraitementListNewTraitement.equals(consultation)) {
                        oldConsultationIdOfTraitementListNewTraitement.getTraitementList().remove(traitementListNewTraitement);
                        oldConsultationIdOfTraitementListNewTraitement = em.merge(oldConsultationIdOfTraitementListNewTraitement);
                    }
                }
            }
            for (Ordonnance ordonnanceListOldOrdonnance : ordonnanceListOld) {
                if (!ordonnanceListNew.contains(ordonnanceListOldOrdonnance)) {
                    ordonnanceListOldOrdonnance.setConsultationId(null);
                    ordonnanceListOldOrdonnance = em.merge(ordonnanceListOldOrdonnance);
                }
            }
            for (Ordonnance ordonnanceListNewOrdonnance : ordonnanceListNew) {
                if (!ordonnanceListOld.contains(ordonnanceListNewOrdonnance)) {
                    Consultation oldConsultationIdOfOrdonnanceListNewOrdonnance = ordonnanceListNewOrdonnance.getConsultationId();
                    ordonnanceListNewOrdonnance.setConsultationId(consultation);
                    ordonnanceListNewOrdonnance = em.merge(ordonnanceListNewOrdonnance);
                    if (oldConsultationIdOfOrdonnanceListNewOrdonnance != null && !oldConsultationIdOfOrdonnanceListNewOrdonnance.equals(consultation)) {
                        oldConsultationIdOfOrdonnanceListNewOrdonnance.getOrdonnanceList().remove(ordonnanceListNewOrdonnance);
                        oldConsultationIdOfOrdonnanceListNewOrdonnance = em.merge(oldConsultationIdOfOrdonnanceListNewOrdonnance);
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
                Integer id = consultation.getId();
                if (findConsultation(id) == null) {
                    throw new NonexistentEntityException("The consultation with id " + id + " no longer exists.");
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
            Consultation consultation;
            try {
                consultation = em.getReference(Consultation.class, id);
                consultation.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The consultation with id " + id + " no longer exists.", enfe);
            }
            Patient patientId = consultation.getPatientId();
            if (patientId != null) {
                patientId.getConsultationList().remove(consultation);
                patientId = em.merge(patientId);
            }
            List<Traitement> traitementList = consultation.getTraitementList();
            for (Traitement traitementListTraitement : traitementList) {
                traitementListTraitement.setConsultationId(null);
                traitementListTraitement = em.merge(traitementListTraitement);
            }
            List<Ordonnance> ordonnanceList = consultation.getOrdonnanceList();
            for (Ordonnance ordonnanceListOrdonnance : ordonnanceList) {
                ordonnanceListOrdonnance.setConsultationId(null);
                ordonnanceListOrdonnance = em.merge(ordonnanceListOrdonnance);
            }
            em.remove(consultation);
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

    public List<Consultation> findConsultationEntities() {
        return findConsultationEntities(true, -1, -1);
    }

    public List<Consultation> findConsultationEntities(int maxResults, int firstResult) {
        return findConsultationEntities(false, maxResults, firstResult);
    }

    private List<Consultation> findConsultationEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Consultation.class));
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

    public Consultation findConsultation(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Consultation.class, id);
        } finally {
            em.close();
        }
    }

    public int getConsultationCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Consultation> rt = cq.from(Consultation.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
