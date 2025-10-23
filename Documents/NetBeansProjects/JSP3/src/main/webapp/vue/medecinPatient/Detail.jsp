<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>MedecinPatient Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>MedecinPatient Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{medecinPatient.medecinPatient.id}" title="Id" />
                    <h:outputText value="MedecinId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{medecinPatient.medecinPatient.medecinId}"/>
                        <h:panelGroup rendered="#{medecinPatient.medecinPatient.medecinId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{medecins.detailSetup}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{medecins.editSetup}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{medecins.destroy}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>
                    <h:outputText value="PatientId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{medecinPatient.medecinPatient.patientId}"/>
                        <h:panelGroup rendered="#{medecinPatient.medecinPatient.patientId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{patient.detailSetup}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{patient.editSetup}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{patient.destroy}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="medecinPatient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinPatientController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>


                </h:panelGrid>
                <br />
                <h:commandLink action="#{medecinPatient.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{medecinPatient.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecinPatient.medecinPatient][medecinPatient.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{medecinPatient.createSetup}" value="New MedecinPatient" />
                <br />
                <h:commandLink action="#{medecinPatient.listSetup}" value="Show All MedecinPatient Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
