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
public class MedecinsController {

    public MedecinsController() {
        pagingInfo = new PagingInfo();
        converter = new MedecinsConverter();
    }
    private Medecins medecins = null;
    private List<Medecins> medecinsItems = null;
    private MedecinsJpaController jpaController = null;
    private MedecinsConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getMedecinsCount());
        }
        return pagingInfo;
    }

    public MedecinsJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new MedecinsJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getMedecinsItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findMedecinsEntities(), false);
    }

    public SelectItem[] getMedecinsItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findMedecinsEntities(), true);
    }

    public Medecins getMedecins() {
        if (medecins == null) {
            medecins = (Medecins) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentMedecins", converter, null);
        }
        if (medecins == null) {
            medecins = new Medecins();
        }
        return medecins;
    }

    public String listSetup() {
        reset(true);
        return "medecins_list";
    }

    public String createSetup() {
        reset(false);
        medecins = new Medecins();
        return "medecins_create";
    }

    public String create() {
        try {
            getJpaController().create(medecins);
            JsfUtil.addSuccessMessage("Medecins was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("medecins_detail");
    }

    public String editSetup() {
        return scalarSetup("medecins_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        medecins = (Medecins) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentMedecins", converter, null);
        if (medecins == null) {
            String requestMedecinsString = JsfUtil.getRequestParameter("jsfcrud.currentMedecins");
            JsfUtil.addErrorMessage("The medecins with id " + requestMedecinsString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String medecinsString = converter.getAsString(FacesContext.getCurrentInstance(), null, medecins);
        String currentMedecinsString = JsfUtil.getRequestParameter("jsfcrud.currentMedecins");
        if (medecinsString == null || medecinsString.length() == 0 || !medecinsString.equals(currentMedecinsString)) {
            String outcome = editSetup();
            if ("medecins_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit medecins. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(medecins);
            JsfUtil.addSuccessMessage("Medecins was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentMedecins");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Medecins was successfully deleted.");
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

    public List<Medecins> getMedecinsItems() {
        if (medecinsItems == null) {
            getPagingInfo();
            medecinsItems = getJpaController().findMedecinsEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return medecinsItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "medecins_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "medecins_list";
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
        medecins = null;
        medecinsItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Medecins newMedecins = new Medecins();
        String newMedecinsString = converter.getAsString(FacesContext.getCurrentInstance(), null, newMedecins);
        String medecinsString = converter.getAsString(FacesContext.getCurrentInstance(), null, medecins);
        if (!newMedecinsString.equals(medecinsString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
