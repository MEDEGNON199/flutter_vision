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
public class ConsultationController {

    public ConsultationController() {
        pagingInfo = new PagingInfo();
        converter = new ConsultationConverter();
    }
    private Consultation consultation = null;
    private List<Consultation> consultationItems = null;
    private ConsultationJpaController jpaController = null;
    private ConsultationConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getConsultationCount());
        }
        return pagingInfo;
    }

    public ConsultationJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new ConsultationJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getConsultationItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findConsultationEntities(), false);
    }

    public SelectItem[] getConsultationItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findConsultationEntities(), true);
    }

    public Consultation getConsultation() {
        if (consultation == null) {
            consultation = (Consultation) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentConsultation", converter, null);
        }
        if (consultation == null) {
            consultation = new Consultation();
        }
        return consultation;
    }

    public String listSetup() {
        reset(true);
        return "consultation_list";
    }

    public String createSetup() {
        reset(false);
        consultation = new Consultation();
        return "consultation_create";
    }

    public String create() {
        try {
            getJpaController().create(consultation);
            JsfUtil.addSuccessMessage("Consultation was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("consultation_detail");
    }

    public String editSetup() {
        return scalarSetup("consultation_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        consultation = (Consultation) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentConsultation", converter, null);
        if (consultation == null) {
            String requestConsultationString = JsfUtil.getRequestParameter("jsfcrud.currentConsultation");
            JsfUtil.addErrorMessage("The consultation with id " + requestConsultationString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String consultationString = converter.getAsString(FacesContext.getCurrentInstance(), null, consultation);
        String currentConsultationString = JsfUtil.getRequestParameter("jsfcrud.currentConsultation");
        if (consultationString == null || consultationString.length() == 0 || !consultationString.equals(currentConsultationString)) {
            String outcome = editSetup();
            if ("consultation_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit consultation. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(consultation);
            JsfUtil.addSuccessMessage("Consultation was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentConsultation");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Consultation was successfully deleted.");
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

    public List<Consultation> getConsultationItems() {
        if (consultationItems == null) {
            getPagingInfo();
            consultationItems = getJpaController().findConsultationEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return consultationItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "consultation_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "consultation_list";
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
        consultation = null;
        consultationItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Consultation newConsultation = new Consultation();
        String newConsultationString = converter.getAsString(FacesContext.getCurrentInstance(), null, newConsultation);
        String consultationString = converter.getAsString(FacesContext.getCurrentInstance(), null, consultation);
        if (!newConsultationString.equals(consultationString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
