<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Traitement Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Traitement Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{traitement.traitement.id}" title="Id" />
                    <h:outputText value="Medicament:"/>
                    <h:outputText value="#{traitement.traitement.medicament}" title="Medicament" />
                    <h:outputText value="Dose:"/>
                    <h:outputText value="#{traitement.traitement.dose}" title="Dose" />
                    <h:outputText value="Duree:"/>
                    <h:outputText value="#{traitement.traitement.duree}" title="Duree" />
                    <h:outputText value="ConsultationId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{traitement.traitement.consultationId}"/>
                        <h:panelGroup rendered="#{traitement.traitement.consultationId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{consultation.detailSetup}">
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement][traitement.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="traitement"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.TraitementController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{consultation.editSetup}">
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement][traitement.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="traitement"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.TraitementController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{consultation.destroy}">
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement][traitement.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="traitement"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.TraitementController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>


                </h:panelGrid>
                <br />
                <h:commandLink action="#{traitement.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement][traitement.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{traitement.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][traitement.traitement][traitement.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{traitement.createSetup}" value="New Traitement" />
                <br />
                <h:commandLink action="#{traitement.listSetup}" value="Show All Traitement Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
