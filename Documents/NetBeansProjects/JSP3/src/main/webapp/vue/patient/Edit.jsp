<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Editing Patient</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Editing Patient</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{patient.patient.id}" title="Id" />
                    <h:outputText value="Nom:"/>
                    <h:inputText id="nom" value="#{patient.patient.nom}" title="Nom" required="true" requiredMessage="The nom field is required." />
                    <h:outputText value="Prenom:"/>
                    <h:inputText id="prenom" value="#{patient.patient.prenom}" title="Prenom" required="true" requiredMessage="The prenom field is required." />
                    <h:outputText value="DateNaissance (MM/dd/yyyy):"/>
                    <h:inputText id="dateNaissance" value="#{patient.patient.dateNaissance}" title="DateNaissance" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:inputText>
                    <h:outputText value="Genre:"/>
                    <h:inputText id="genre" value="#{patient.patient.genre}" title="Genre" />
                    <h:outputText value="Adresse:"/>
                    <h:inputText id="adresse" value="#{patient.patient.adresse}" title="Adresse" />
                    <h:outputText value="Telephone:"/>
                    <h:inputText id="telephone" value="#{patient.patient.telephone}" title="Telephone" />
                    <h:outputText value="MedecinId:"/>
                    <h:selectOneMenu id="medecinId" value="#{patient.patient.medecinId}" title="MedecinId" >
                        <f:selectItems value="#{medecins.medecinsItemsAvailableSelectOne}"/>
                    </h:selectOneMenu>
                    <h:outputText value="MedecinPatientList:"/>
                    <h:selectManyListbox id="medecinPatientList" value="#{patient.patient.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].medecinPatientList}" title="MedecinPatientList" size="6" converter="#{medecinPatient.converter}" >
                        <f:selectItems value="#{medecinPatient.medecinPatientItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>
                    <h:outputText value="RendezvousList:"/>
                    <h:selectManyListbox id="rendezvousList" value="#{patient.patient.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].rendezvousList}" title="RendezvousList" size="6" converter="#{rendezvous.converter}" >
                        <f:selectItems value="#{rendezvous.rendezvousItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>
                    <h:outputText value="ConsultationList:"/>
                    <h:selectManyListbox id="consultationList" value="#{patient.patient.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].consultationList}" title="ConsultationList" size="6" converter="#{consultation.converter}" >
                        <f:selectItems value="#{consultation.consultationItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>
                    <h:outputText value="HospitalisationList:"/>
                    <h:selectManyListbox id="hospitalisationList" value="#{patient.patient.jsfcrud_transform[jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.collectionToArray][jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method.arrayToList].hospitalisationList}" title="HospitalisationList" size="6" converter="#{hospitalisation.converter}" >
                        <f:selectItems value="#{hospitalisation.hospitalisationItemsAvailableSelectMany}"/>
                    </h:selectManyListbox>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{patient.edit}" value="Save">
                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{patient.detailSetup}" value="Show" immediate="true">
                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                </h:commandLink>
                <br />
                <h:commandLink action="#{patient.listSetup}" value="Show All Patient Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
