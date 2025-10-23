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
public class HospitalisationController {

    public HospitalisationController() {
        pagingInfo = new PagingInfo();
        converter = new HospitalisationConverter();
    }
    private Hospitalisation hospitalisation = null;
    private List<Hospitalisation> hospitalisationItems = null;
    private HospitalisationJpaController jpaController = null;
    private HospitalisationConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getHospitalisationCount());
        }
        return pagingInfo;
    }

    public HospitalisationJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new HospitalisationJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getHospitalisationItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findHospitalisationEntities(), false);
    }

    public SelectItem[] getHospitalisationItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findHospitalisationEntities(), true);
    }

    public Hospitalisation getHospitalisation() {
        if (hospitalisation == null) {
            hospitalisation = (Hospitalisation) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentHospitalisation", converter, null);
        }
        if (hospitalisation == null) {
            hospitalisation = new Hospitalisation();
        }
        return hospitalisation;
    }

    public String listSetup() {
        reset(true);
        return "hospitalisation_list";
    }

    public String createSetup() {
        reset(false);
        hospitalisation = new Hospitalisation();
        return "hospitalisation_create";
    }

    public String create() {
        try {
            getJpaController().create(hospitalisation);
            JsfUtil.addSuccessMessage("Hospitalisation was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("hospitalisation_detail");
    }

    public String editSetup() {
        return scalarSetup("hospitalisation_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        hospitalisation = (Hospitalisation) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentHospitalisation", converter, null);
        if (hospitalisation == null) {
            String requestHospitalisationString = JsfUtil.getRequestParameter("jsfcrud.currentHospitalisation");
            JsfUtil.addErrorMessage("The hospitalisation with id " + requestHospitalisationString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String hospitalisationString = converter.getAsString(FacesContext.getCurrentInstance(), null, hospitalisation);
        String currentHospitalisationString = JsfUtil.getRequestParameter("jsfcrud.currentHospitalisation");
        if (hospitalisationString == null || hospitalisationString.length() == 0 || !hospitalisationString.equals(currentHospitalisationString)) {
            String outcome = editSetup();
            if ("hospitalisation_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit hospitalisation. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(hospitalisation);
            JsfUtil.addSuccessMessage("Hospitalisation was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentHospitalisation");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Hospitalisation was successfully deleted.");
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

    public List<Hospitalisation> getHospitalisationItems() {
        if (hospitalisationItems == null) {
            getPagingInfo();
            hospitalisationItems = getJpaController().findHospitalisationEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return hospitalisationItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "hospitalisation_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "hospitalisation_list";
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
        hospitalisation = null;
        hospitalisationItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Hospitalisation newHospitalisation = new Hospitalisation();
        String newHospitalisationString = converter.getAsString(FacesContext.getCurrentInstance(), null, newHospitalisation);
        String hospitalisationString = converter.getAsString(FacesContext.getCurrentInstance(), null, hospitalisation);
        if (!newHospitalisationString.equals(hospitalisationString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
