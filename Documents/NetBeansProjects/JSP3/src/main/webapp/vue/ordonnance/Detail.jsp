<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Ordonnance Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Ordonnance Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{ordonnance.ordonnance.id}" title="Id" />
                    <h:outputText value="Medicament:"/>
                    <h:outputText value="#{ordonnance.ordonnance.medicament}" title="Medicament" />
                    <h:outputText value="Quantite:"/>
                    <h:outputText value="#{ordonnance.ordonnance.quantite}" title="Quantite" />
                    <h:outputText value="ConsultationId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{ordonnance.ordonnance.consultationId}"/>
                        <h:panelGroup rendered="#{ordonnance.ordonnance.consultationId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{consultation.detailSetup}">
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance][ordonnance.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="ordonnance"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.OrdonnanceController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{consultation.editSetup}">
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance][ordonnance.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="ordonnance"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.OrdonnanceController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{consultation.destroy}">
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance][ordonnance.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance.consultationId][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="ordonnance"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.OrdonnanceController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>


                </h:panelGrid>
                <br />
                <h:commandLink action="#{ordonnance.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance][ordonnance.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{ordonnance.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][ordonnance.ordonnance][ordonnance.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{ordonnance.createSetup}" value="New Ordonnance" />
                <br />
                <h:commandLink action="#{ordonnance.listSetup}" value="Show All Ordonnance Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
