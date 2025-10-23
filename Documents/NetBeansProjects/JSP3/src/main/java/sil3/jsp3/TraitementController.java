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
public class TraitementController {

    public TraitementController() {
        pagingInfo = new PagingInfo();
        converter = new TraitementConverter();
    }
    private Traitement traitement = null;
    private List<Traitement> traitementItems = null;
    private TraitementJpaController jpaController = null;
    private TraitementConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getTraitementCount());
        }
        return pagingInfo;
    }

    public TraitementJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new TraitementJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getTraitementItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findTraitementEntities(), false);
    }

    public SelectItem[] getTraitementItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findTraitementEntities(), true);
    }

    public Traitement getTraitement() {
        if (traitement == null) {
            traitement = (Traitement) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentTraitement", converter, null);
        }
        if (traitement == null) {
            traitement = new Traitement();
        }
        return traitement;
    }

    public String listSetup() {
        reset(true);
        return "traitement_list";
    }

    public String createSetup() {
        reset(false);
        traitement = new Traitement();
        return "traitement_create";
    }

    public String create() {
        try {
            getJpaController().create(traitement);
            JsfUtil.addSuccessMessage("Traitement was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("traitement_detail");
    }

    public String editSetup() {
        return scalarSetup("traitement_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        traitement = (Traitement) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentTraitement", converter, null);
        if (traitement == null) {
            String requestTraitementString = JsfUtil.getRequestParameter("jsfcrud.currentTraitement");
            JsfUtil.addErrorMessage("The traitement with id " + requestTraitementString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String traitementString = converter.getAsString(FacesContext.getCurrentInstance(), null, traitement);
        String currentTraitementString = JsfUtil.getRequestParameter("jsfcrud.currentTraitement");
        if (traitementString == null || traitementString.length() == 0 || !traitementString.equals(currentTraitementString)) {
            String outcome = editSetup();
            if ("traitement_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit traitement. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(traitement);
            JsfUtil.addSuccessMessage("Traitement was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentTraitement");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Traitement was successfully deleted.");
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

    public List<Traitement> getTraitementItems() {
        if (traitementItems == null) {
            getPagingInfo();
            traitementItems = getJpaController().findTraitementEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return traitementItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "traitement_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "traitement_list";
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
        traitement = null;
        traitementItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Traitement newTraitement = new Traitement();
        String newTraitementString = converter.getAsString(FacesContext.getCurrentInstance(), null, newTraitement);
        String traitementString = converter.getAsString(FacesContext.getCurrentInstance(), null, traitement);
        if (!newTraitementString.equals(traitementString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
