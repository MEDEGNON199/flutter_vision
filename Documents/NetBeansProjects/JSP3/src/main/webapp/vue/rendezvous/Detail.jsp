<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Rendezvous Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Rendezvous Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{rendezvous.rendezvous.id}" title="Id" />
                    <h:outputText value="Medecin:"/>
                    <h:outputText value="#{rendezvous.rendezvous.medecin}" title="Medecin" />
                    <h:outputText value="DateHeure:"/>
                    <h:outputText value="#{rendezvous.rendezvous.dateHeure}" title="DateHeure" >
                        <f:convertDateTime pattern="MM/dd/yyyy HH:mm:ss" />
                    </h:outputText>
                    <h:outputText value="PatientId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{rendezvous.rendezvous.patientId}"/>
                        <h:panelGroup rendered="#{rendezvous.rendezvous.patientId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{patient.detailSetup}">
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous][rendezvous.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="rendezvous"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.RendezvousController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{patient.editSetup}">
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous][rendezvous.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="rendezvous"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.RendezvousController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{patient.destroy}">
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous][rendezvous.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="rendezvous"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.RendezvousController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>


                </h:panelGrid>
                <br />
                <h:commandLink action="#{rendezvous.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous][rendezvous.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{rendezvous.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][rendezvous.rendezvous][rendezvous.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{rendezvous.createSetup}" value="New Rendezvous" />
                <br />
                <h:commandLink action="#{rendezvous.listSetup}" value="Show All Rendezvous Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
