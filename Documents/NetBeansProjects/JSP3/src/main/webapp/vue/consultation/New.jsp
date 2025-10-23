<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>New Consultation</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>New Consultation</h1>
            <h:form>
                <h:inputHidden id="validateCreateField" validator="#{consultation.validateCreate}" value="value"/>
                <h:panelGrid columns="2">
                    <h:outputText value="Medecin:"/>
                    <h:inputText id="medecin" value="#{consultation.consultation.medecin}" title="Medecin" />
                    <h:outputText value="DateConsultation (MM/dd/yyyy):"/>
                    <h:inputText id="dateConsultation" value="#{consultation.consultation.dateConsultation}" title="DateConsultation" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:inputText>
                    <h:outputText value="Diagnostic:"/>
                    <h:inputText id="diagnostic" value="#{consultation.consultation.diagnostic}" title="Diagnostic" />
                    <h:outputText value="TraitementList:"/>
                    <h:selectManyListbox id="traitementList" value="#{consultation.consultation.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].traitementList}" title="TraitementList" size="6" converter="#{traitement.converter}" >
                        <f:selectItems value="#{traitement.traitementItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>
                    <h:outputText value="OrdonnanceList:"/>
                    <h:selectManyListbox id="ordonnanceList" value="#{consultation.consultation.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].ordonnanceList}" title="OrdonnanceList" size="6" converter="#{ordonnance.converter}" >
                        <f:selectItems value="#{ordonnance.ordonnanceItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>
                    <h:outputText value="PatientId:"/>
                    <h:selectOneMenu id="patientId" value="#{consultation.consultation.patientId}" title="PatientId" >
                        <f:selectItems value="#{patient.patientItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{consultation.create}" value="Create"/>
                <br />
                <br />
                <h:commandLink action="#{consultation.listSetup}" value="Show All Consultation Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
