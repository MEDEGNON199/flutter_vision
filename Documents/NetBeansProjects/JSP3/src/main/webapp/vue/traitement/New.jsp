<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>New Traitement</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>New Traitement</h1>
            <h:form>
                <h:inputHidden id="validateCreateField" validator="#{traitement.validateCreate}" value="value"/>
                <h:panelGrid columns="2">
                    <h:outputText value="Medicament:"/>
                    <h:inputText id="medicament" value="#{traitement.traitement.medicament}" title="Medicament" />
                    <h:outputText value="Dose:"/>
                    <h:inputText id="dose" value="#{traitement.traitement.dose}" title="Dose" />
                    <h:outputText value="Duree:"/>
                    <h:inputText id="duree" value="#{traitement.traitement.duree}" title="Duree" />
                    <h:outputText value="ConsultationId:"/>
                    <h:selectOneMenu id="consultationId" value="#{traitement.traitement.consultationId}" title="ConsultationId" >
                        <f:selectItems value="#{consultation.consultationItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{traitement.create}" value="Create"/>
                <br />
                <br />
                <h:commandLink action="#{traitement.listSetup}" value="Show All Traitement Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
