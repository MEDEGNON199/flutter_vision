<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>New MedecinPatient</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>New MedecinPatient</h1>
            <h:form>
                <h:inputHidden id="validateCreateField" validator="#{medecinPatient.validateCreate}" value="value"/>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:inputText id="id" value="#{medecinPatient.medecinPatient.id}" title="Id" required="true" requiredMessage="The id field is required." />
                    <h:outputText value="MedecinId:"/>
                    <h:selectOneMenu id="medecinId" value="#{medecinPatient.medecinPatient.medecinId}" title="MedecinId" >
                        <f:selectItems value="#{medecins.medecinsItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>
                    <h:outputText value="PatientId:"/>
                    <h:selectOneMenu id="patientId" value="#{medecinPatient.medecinPatient.patientId}" title="PatientId" >
                        <f:selectItems value="#{patient.patientItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{medecinPatient.create}" value="Create"/>
                <br />
                <br />
                <h:commandLink action="#{medecinPatient.listSetup}" value="Show All MedecinPatient Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
