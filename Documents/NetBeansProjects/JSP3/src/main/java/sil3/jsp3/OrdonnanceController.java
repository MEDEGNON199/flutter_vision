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
public class OrdonnanceController {

    public OrdonnanceController() {
        pagingInfo = new PagingInfo();
        converter = new OrdonnanceConverter();
    }
    private Ordonnance ordonnance = null;
    private List<Ordonnance> ordonnanceItems = null;
    private OrdonnanceJpaController jpaController = null;
    private OrdonnanceConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getOrdonnanceCount());
        }
        return pagingInfo;
    }

    public OrdonnanceJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new OrdonnanceJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getOrdonnanceItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findOrdonnanceEntities(), false);
    }

    public SelectItem[] getOrdonnanceItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findOrdonnanceEntities(), true);
    }

    public Ordonnance getOrdonnance() {
        if (ordonnance == null) {
            ordonnance = (Ordonnance) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentOrdonnance", converter, null);
        }
        if (ordonnance == null) {
            ordonnance = new Ordonnance();
        }
        return ordonnance;
    }

    public String listSetup() {
        reset(true);
        return "ordonnance_list";
    }

    public String createSetup() {
        reset(false);
        ordonnance = new Ordonnance();
        return "ordonnance_create";
    }

    public String create() {
        try {
            getJpaController().create(ordonnance);
            JsfUtil.addSuccessMessage("Ordonnance was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("ordonnance_detail");
    }

    public String editSetup() {
        return scalarSetup("ordonnance_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        ordonnance = (Ordonnance) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentOrdonnance", converter, null);
        if (ordonnance == null) {
            String requestOrdonnanceString = JsfUtil.getRequestParameter("jsfcrud.currentOrdonnance");
            JsfUtil.addErrorMessage("The ordonnance with id " + requestOrdonnanceString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String ordonnanceString = converter.getAsString(FacesContext.getCurrentInstance(), null, ordonnance);
        String currentOrdonnanceString = JsfUtil.getRequestParameter("jsfcrud.currentOrdonnance");
        if (ordonnanceString == null || ordonnanceString.length() == 0 || !ordonnanceString.equals(currentOrdonnanceString)) {
            String outcome = editSetup();
            if ("ordonnance_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit ordonnance. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(ordonnance);
            JsfUtil.addSuccessMessage("Ordonnance was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentOrdonnance");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Ordonnance was successfully deleted.");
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

    public List<Ordonnance> getOrdonnanceItems() {
        if (ordonnanceItems == null) {
            getPagingInfo();
            ordonnanceItems = getJpaController().findOrdonnanceEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return ordonnanceItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "ordonnance_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "ordonnance_list";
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
        ordonnance = null;
        ordonnanceItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Ordonnance newOrdonnance = new Ordonnance();
        String newOrdonnanceString = converter.getAsString(FacesContext.getCurrentInstance(), null, newOrdonnance);
        String ordonnanceString = converter.getAsString(FacesContext.getCurrentInstance(), null, ordonnance);
        if (!newOrdonnanceString.equals(ordonnanceString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
