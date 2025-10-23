/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sil3.jsp3;

import jakarta.annotation.Resource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import jakarta.faces.FacesException;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.model.SelectItem;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import jakarta.transaction.UserTransaction;
import java.util.List;
import sil3.jsp3.util.JsfUtil;
import sil3.jsp3.exceptions.NonexistentEntityException;
import sil3.jsp3.util.PagingInfo;

/**
 *
 * @author user
 */
public class PatientController {

    public PatientController() {
        pagingInfo = new PagingInfo();
        converter = new PatientConverter();
    }
    private Patient patient = null;
    private List<Patient> patientItems = null;
    private PatientJpaController jpaController = null;
    private PatientConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getPatientCount());
        }
        return pagingInfo;
    }

    public PatientJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new PatientJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getPatientItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findPatientEntities(), false);
    }

    public SelectItem[] getPatientItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findPatientEntities(), true);
    }

    public Patient getPatient() {
        if (patient == null) {
            patient = (Patient) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentPatient", converter, null);
        }
        if (patient == null) {
            patient = new Patient();
        }
        return patient;
    }

    public String listSetup() {
        reset(true);
        return "patient_list";
    }

    public String createSetup() {
        reset(false);
        patient = new Patient();
        return "patient_create";
    }

    public String create() {
        try {
            getJpaController().create(patient);
            JsfUtil.addSuccessMessage("Patient was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("patient_detail");
    }

    public String editSetup() {
        return scalarSetup("patient_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        patient = (Patient) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentPatient", converter, null);
        if (patient == null) {
            String requestPatientString = JsfUtil.getRequestParameter("jsfcrud.currentPatient");
            JsfUtil.addErrorMessage("The patient with id " + requestPatientString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String patientString = converter.getAsString(FacesContext.getCurrentInstance(), null, patient);
        String currentPatientString = JsfUtil.getRequestParameter("jsfcrud.currentPatient");
        if (patientString == null || patientString.length() == 0 || !patientString.equals(currentPatientString)) {
            String outcome = editSetup();
            if ("patient_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit patient. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(patient);
            JsfUtil.addSuccessMessage("Patient was successfully updated.");
        } catch (NonexistentEntityException ne) {
            JsfUtil.addErrorMessage(ne.getLocalizedMessage());
            return listSetup();
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return detailSetup();
    }

    public String destroy() {
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentPatient");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Patient was successfully deleted.");
        } catch (NonexistentEntityException ne) {
            JsfUtil.addErrorMessage(ne.getLocalizedMessage());
            return relatedOrListOutcome();
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return relatedOrListOutcome();
    }

    private String relatedOrListOutcome() {
        String relatedControllerOutcome = relatedControllerOutcome();
        if (relatedControllerOutcome != null) {
            return relatedControllerOutcome;
        }
        return listSetup();
    }

    public List<Patient> getPatientItems() {
        if (patientItems == null) {
            getPagingInfo();
            patientItems = getJpaController().findPatientEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return patientItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "patient_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "patient_list";
    }

    private String relatedControllerOutcome() {
        String relatedControllerString = JsfUtil.getRequestParameter("jsfcrud.relatedController");
        String relatedControllerTypeString = JsfUtil.getRequestParameter("jsfcrud.relatedControllerType");
        if (relatedControllerString != null && relatedControllerTypeString != null) {
            FacesContext context = FacesContext.getCurrentInstance();
            Object relatedController = context.getApplication().getELResolver().getValue(context.getELContext(), null, relatedControllerString);
            try {
                Class<?> relatedControllerType = Class.forName(relatedControllerTypeString);
                Method detailSetupMethod = relatedControllerType.getMethod("detailSetup");
                return (String) detailSetupMethod.invoke(relatedController);
            } catch (ClassNotFoundException e) {
                throw new FacesException(e);
            } catch (NoSuchMethodException e) {
                throw new FacesException(e);
            } catch (IllegalAccessException e) {
                throw new FacesException(e);
            } catch (InvocationTargetException e) {
                throw new FacesException(e);
            }
        }
        return null;
    }

    private void reset(boolean resetFirstItem) {
        patient = null;
        patientItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Patient newPatient = new Patient();
        String newPatientString = converter.getAsString(FacesContext.getCurrentInstance(), null, newPatient);
        String patientString = converter.getAsString(FacesContext.getCurrentInstance(), null, patient);
        if (!newPatientString.equals(patientString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
