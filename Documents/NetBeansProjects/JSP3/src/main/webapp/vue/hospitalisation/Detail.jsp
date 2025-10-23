<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Hospitalisation Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Hospitalisation Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{hospitalisation.hospitalisation.id}" title="Id" />
                    <h:outputText value="DateEntree:"/>
                    <h:outputText value="#{hospitalisation.hospitalisation.dateEntree}" title="DateEntree" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:outputText>
                    <h:outputText value="DateSortie:"/>
                    <h:outputText value="#{hospitalisation.hospitalisation.dateSortie}" title="DateSortie" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:outputText>
                    <h:outputText value="Service:"/>
                    <h:outputText value="#{hospitalisation.hospitalisation.service}" title="Service" />
                    <h:outputText value="PatientId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{hospitalisation.hospitalisation.patientId}"/>
                        <h:panelGroup rendered="#{hospitalisation.hospitalisation.patientId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{patient.detailSetup}">
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="hospitalisation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.HospitalisationController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{patient.editSetup}">
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="hospitalisation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.HospitalisationController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{patient.destroy}">
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="hospitalisation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.HospitalisationController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>


                </h:panelGrid>
                <br />
                <h:commandLink action="#{hospitalisation.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{hospitalisation.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][hospitalisation.hospitalisation][hospitalisation.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{hospitalisation.createSetup}" value="New Hospitalisation" />
                <br />
                <h:commandLink action="#{hospitalisation.listSetup}" value="Show All Hospitalisation Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
