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
public class UsersController {

    public UsersController() {
        pagingInfo = new PagingInfo();
        converter = new UsersConverter();
    }
    private Users users = null;
    private List<Users> usersItems = null;
    private UsersJpaController jpaController = null;
    private UsersConverter converter = null;
    private PagingInfo pagingInfo = null;
    @Resource
    private UserTransaction utx = null;
    @PersistenceUnit(unitName = "my_persistence_unit")
    private EntityManagerFactory emf = null;

    public PagingInfo getPagingInfo() {
        if (pagingInfo.getItemCount() == -1) {
            pagingInfo.setItemCount(getJpaController().getUsersCount());
        }
        return pagingInfo;
    }

    public UsersJpaController getJpaController() {
        if (jpaController == null) {
            jpaController = new UsersJpaController(utx, emf);
        }
        return jpaController;
    }

    public SelectItem[] getUsersItemsAvailableSelectMany() {
        return JsfUtil.getSelectItems(getJpaController().findUsersEntities(), false);
    }

    public SelectItem[] getUsersItemsAvailableSelectOne() {
        return JsfUtil.getSelectItems(getJpaController().findUsersEntities(), true);
    }

    public Users getUsers() {
        if (users == null) {
            users = (Users) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentUsers", converter, null);
        }
        if (users == null) {
            users = new Users();
        }
        return users;
    }

    public String listSetup() {
        reset(true);
        return "users_list";
    }

    public String createSetup() {
        reset(false);
        users = new Users();
        return "users_create";
    }

    public String create() {
        try {
            getJpaController().create(users);
            JsfUtil.addSuccessMessage("Users was successfully created.");
        } catch (Exception e) {
            JsfUtil.ensureAddErrorMessage(e, "A persistence error occurred.");
            return null;
        }
        return listSetup();
    }

    public String detailSetup() {
        return scalarSetup("users_detail");
    }

    public String editSetup() {
        return scalarSetup("users_edit");
    }

    private String scalarSetup(String destination) {
        reset(false);
        users = (Users) JsfUtil.getObjectFromRequestParameter("jsfcrud.currentUsers", converter, null);
        if (users == null) {
            String requestUsersString = JsfUtil.getRequestParameter("jsfcrud.currentUsers");
            JsfUtil.addErrorMessage("The users with id " + requestUsersString + " no longer exists.");
            return relatedOrListOutcome();
        }
        return destination;
    }

    public String edit() {
        String usersString = converter.getAsString(FacesContext.getCurrentInstance(), null, users);
        String currentUsersString = JsfUtil.getRequestParameter("jsfcrud.currentUsers");
        if (usersString == null || usersString.length() == 0 || !usersString.equals(currentUsersString)) {
            String outcome = editSetup();
            if ("users_edit".equals(outcome)) {
                JsfUtil.addErrorMessage("Could not edit users. Try again.");
            }
            return outcome;
        }
        try {
            getJpaController().edit(users);
            JsfUtil.addSuccessMessage("Users was successfully updated.");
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
        String idAsString = JsfUtil.getRequestParameter("jsfcrud.currentUsers");
        Integer id = java.lang.Integer.valueOf(idAsString);
        try {
            getJpaController().destroy(id);
            JsfUtil.addSuccessMessage("Users was successfully deleted.");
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

    public List<Users> getUsersItems() {
        if (usersItems == null) {
            getPagingInfo();
            usersItems = getJpaController().findUsersEntities(pagingInfo.getBatchSize(), pagingInfo.getFirstItem());
        }
        return usersItems;
    }

    public String next() {
        reset(false);
        getPagingInfo().nextPage();
        return "users_list";
    }

    public String prev() {
        reset(false);
        getPagingInfo().previousPage();
        return "users_list";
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
        users = null;
        usersItems = null;
        pagingInfo.setItemCount(-1);
        if (resetFirstItem) {
            pagingInfo.setFirstItem(0);
        }
    }

    public void validateCreate(FacesContext facesContext, UIComponent component, Object value) {
        Users newUsers = new Users();
        String newUsersString = converter.getAsString(FacesContext.getCurrentInstance(), null, newUsers);
        String usersString = converter.getAsString(FacesContext.getCurrentInstance(), null, users);
        if (!newUsersString.equals(usersString)) {
            createSetup();
        }
    }

    public Converter getConverter() {
        return converter;
    }
    
}
