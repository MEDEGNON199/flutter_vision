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
public class MedecinPatientController {

    public MedecinPatientController() {
        pagingInfo = new PagingInfo();
        converter = new MedecinPatientConverter();
    }
    private MedecinPatient medecinPatient = null;
    private List<MedecinPatient> medecinPatientItems = null;
    private MedecinPatientJpaController jpaController = null;
    private MedecinPatientConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getMedecinPatientCount());
        }
        return pagingInfo;
    }

    public MedecinPatientJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new MedecinPatientJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getMedecinPatientItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findMedecinPatientEntities(), false);
    }

    public SelectItem[] getMedecinPatientItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findMedecinPatientEntities(), true);
    }

    public MedecinPatient getMedecinPatient() {
        if (medecinPatient == null) {
            medecinPatient = (MedecinPatient) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentMedecinPatient", converter, null);
        }
        if (medecinPatient == null) {
            medecinPatient = new MedecinPatient();
        }
        return medecinPatient;
    }

    public String listSetup() {
        reset(true);
        return "medecinPatient_list";
    }

    public String createSetup() {
        reset(false);
        medecinPatient = new MedecinPatient();
        return "medecinPatient_create";
    }

    public String create() {
        try {
            getJpaController().create(medecinPatient);
            JsfUtil.addSuccessMessage("MedecinPatient was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("medecinPatient_detail");
    }

    public String editSetup() {
        return scalarSetup("medecinPatient_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        medecinPatient = (MedecinPatient) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentMedecinPatient", converter, null);
        if (medecinPatient == null) {
            String requestMedecinPatientString = JsfUtil.getRequestParameter("jsfcrud.currentMedecinPatient");
            JsfUtil.addErrorMessage("The medecinPatient with id " + requestMedecinPatientString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String medecinPatientString = converter.getAsString(FacesContext.getCurrentInstance(), null, medecinPatient);
        String currentMedecinPatientString = JsfUtil.getRequestParameter("jsfcrud.currentMedecinPatient");
        if (medecinPatientString == null || medecinPatientString.length() == 0 || !medecinPatientString.equals(currentMedecinPatientString)) {
            String outcome = editSetup();
            if ("medecinPatient_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit medecinPatient. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(medecinPatient);
            JsfUtil.addSuccessMessage("MedecinPatient was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentMedecinPatient");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("MedecinPatient was successfully deleted.");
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

    public List<MedecinPatient> getMedecinPatientItems() {
        if (medecinPatientItems == null) {
            getPagingInfo();
            medecinPatientItems = getJpaController().findMedecinPatientEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return medecinPatientItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "medecinPatient_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "medecinPatient_list";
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
        medecinPatient = null;
        medecinPatientItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        MedecinPatient newMedecinPatient = new MedecinPatient();
        String newMedecinPatientString = converter.getAsString(FacesContext.getCurrentInstance(), null, newMedecinPatient);
        String medecinPatientString = converter.getAsString(FacesContext.getCurrentInstance(), null, medecinPatient);
        if (!newMedecinPatientString.equals(medecinPatientString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
