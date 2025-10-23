<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Medecins Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Medecins Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{medecins.medecins.id}" title="Id" />
                    <h:outputText value="Nom:"/>
                    <h:outputText value="#{medecins.medecins.nom}" title="Nom" />
                    <h:outputText value="Prenom:"/>
                    <h:outputText value="#{medecins.medecins.prenom}" title="Prenom" />
                    <h:outputText value="Specialite:"/>
                    <h:outputText value="#{medecins.medecins.specialite}" title="Specialite" />
                    <h:outputText value="Email:"/>
                    <h:outputText value="#{medecins.medecins.email}" title="Email" />
                    <h:outputText value="Telephone:"/>
                    <h:outputText value="#{medecins.medecins.telephone}" title="Telephone" />
                    <h:outputText value="Username:"/>
                    <h:outputText value="#{medecins.medecins.username}" title="Username" />
                    <h:outputText value="Password:"/>
                    <h:outputText value="#{medecins.medecins.password}" title="Password" />

                    <h:outputText value="PatientList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty medecins.medecins.patientList}" value="(No Items)"/>
                        <h:dataTable value="#{medecins.medecins.patientList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty medecins.medecins.patientList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Nom"/>
                                </f:facet>
                                <h:outputText value="#{item.nom}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Prenom"/>
                                </f:facet>
                                <h:outputText value="#{item.prenom}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="DateNaissance"/>
                                </f:facet>
                                <h:outputText value="#{item.dateNaissance}">
                                    <f:convertDateTime pattern="MM/dd/yyyy" />
                                </h:outputText>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Genre"/>
                                </f:facet>
                                <h:outputText value="#{item.genre}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Adresse"/>
                                </f:facet>
                                <h:outputText value="#{item.adresse}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Telephone"/>
                                </f:facet>
                                <h:outputText value="#{item.telephone}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="MedecinId"/>
                                </f:facet>
                                <h:outputText value="#{item.medecinId}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText escape="false" value="&nbsp;"/>
                                </f:facet>
                                <h:commandLink value="Show" action="#{patient.detailSetup}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{patient.editSetup}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{patient.destroy}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>
                    <h:outputText value="MedecinPatientList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty medecins.medecins.medecinPatientList}" value="(No Items)"/>
                        <h:dataTable value="#{medecins.medecins.medecinPatientList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty medecins.medecins.medecinPatientList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="MedecinId"/>
                                </f:facet>
                                <h:outputText value="#{item.medecinId}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="PatientId"/>
                                </f:facet>
                                <h:outputText value="#{item.patientId}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText escape="false" value="&nbsp;"/>
                                </f:facet>
                                <h:commandLink value="Show" action="#{medecinPatient.detailSetup}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{medecinPatient.editSetup}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{medecinPatient.destroy}">
                                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="medecins" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.MedecinsController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{medecins.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{medecins.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][medecins.medecins][medecins.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{medecins.createSetup}" value="New Medecins" />
                <br />
                <h:commandLink action="#{medecins.listSetup}" value="Show All Medecins Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
