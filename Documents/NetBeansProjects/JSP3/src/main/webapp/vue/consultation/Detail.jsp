<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Consultation Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Consultation Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{consultation.consultation.id}" title="Id" />
                    <h:outputText value="Medecin:"/>
                    <h:outputText value="#{consultation.consultation.medecin}" title="Medecin" />
                    <h:outputText value="DateConsultation:"/>
                    <h:outputText value="#{consultation.consultation.dateConsultation}" title="DateConsultation" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:outputText>
                    <h:outputText value="Diagnostic:"/>
                    <h:outputText value="#{consultation.consultation.diagnostic}" title="Diagnostic" />
                    <h:outputText value="PatientId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{consultation.consultation.patientId}"/>
                        <h:panelGroup rendered="#{consultation.consultation.patientId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{patient.detailSetup}">
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="consultation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{patient.editSetup}">
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="consultation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{patient.destroy}">
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation.patientId][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="consultation"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>

                    <h:outputText value="TraitementList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty consultation.consultation.traitementList}" value="(No Items)"/>
                        <h:dataTable value="#{consultation.consultation.traitementList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty consultation.consultation.traitementList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Medicament"/>
                                </f:facet>
                                <h:outputText value="#{item.medicament}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Dose"/>
                                </f:facet>
                                <h:outputText value="#{item.dose}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Duree"/>
                                </f:facet>
                                <h:outputText value="#{item.duree}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="ConsultationId"/>
                                </f:facet>
                                <h:outputText value="#{item.consultationId}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText escape="false" value="&nbsp;"/>
                                </f:facet>
                                <h:commandLink value="Show" action="#{traitement.detailSetup}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{traitement.editSetup}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{traitement.destroy}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>
                    <h:outputText value="OrdonnanceList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty consultation.consultation.ordonnanceList}" value="(No Items)"/>
                        <h:dataTable value="#{consultation.consultation.ordonnanceList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty consultation.consultation.ordonnanceList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Medicament"/>
                                </f:facet>
                                <h:outputText value="#{item.medicament}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Quantite"/>
                                </f:facet>
                                <h:outputText value="#{item.quantite}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="ConsultationId"/>
                                </f:facet>
                                <h:outputText value="#{item.consultationId}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText escape="false" value="&nbsp;"/>
                                </f:facet>
                                <h:commandLink value="Show" action="#{ordonnance.detailSetup}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{ordonnance.editSetup}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{ordonnance.destroy}">
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="consultation" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.ConsultationController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{consultation.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{consultation.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][consultation.consultation][consultation.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{consultation.createSetup}" value="New Consultation" />
                <br />
                <h:commandLink action="#{consultation.listSetup}" value="Show All Consultation Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
