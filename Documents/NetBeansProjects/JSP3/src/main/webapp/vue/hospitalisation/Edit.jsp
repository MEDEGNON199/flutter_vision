<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Editing Hospitalisation</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Editing Hospitalisation</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{hospitalisation.hospitalisation.id}" title="Id" />
                    <h:outputText value="DateEntree (MM/dd/yyyy):"/>
                    <h:inputText id="dateEntree" value="#{hospitalisation.hospitalisation.dateEntree}" title="DateEntree" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:inputText>
                    <h:outputText value="DateSortie (MM/dd/yyyy):"/>
                    <h:inputText id="dateSortie" value="#{hospitalisation.hospitalisation.dateSortie}" title="DateSortie" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:inputText>
                    <h:outputText value="Service:"/>
                    <h:inputText id="service" value="#{hospitalisation.hospitalisation.service}" title="Service" />
                    <h:outputText value="PatientId:"/>
                    <h:selectOneMenu id="patientId" value="#{hospitalisation.hospitalisation.patientId}" title="PatientId" >
                        <f:selectItems value="#{patient.patientItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{hospitalisation.edit}" value="Save">
                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}"/>
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{hospitalisation.detailSetup}" value="Show" immediate="true">
                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}"/>
                </h:commandLink>
                <br />
                <h:commandLink action="#{hospitalisation.listSetup}" value="Show All Hospitalisation Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
