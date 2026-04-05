<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Patient Detail</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Patient Detail</h1>
            <h:form>
                <h:panelGrid columns="2">
                    <h:outputText value="Id:"/>
                    <h:outputText value="#{patient.patient.id}" title="Id" />
                    <h:outputText value="Nom:"/>
                    <h:outputText value="#{patient.patient.nom}" title="Nom" />
                    <h:outputText value="Prenom:"/>
                    <h:outputText value="#{patient.patient.prenom}" title="Prenom" />
                    <h:outputText value="DateNaissance:"/>
                    <h:outputText value="#{patient.patient.dateNaissance}" title="DateNaissance" >
                        <f:convertDateTime pattern="MM/dd/yyyy" />
                    </h:outputText>
                    <h:outputText value="Genre:"/>
                    <h:outputText value="#{patient.patient.genre}" title="Genre" />
                    <h:outputText value="Adresse:"/>
                    <h:outputText value="#{patient.patient.adresse}" title="Adresse" />
                    <h:outputText value="Telephone:"/>
                    <h:outputText value="#{patient.patient.telephone}" title="Telephone" />
                    <h:outputText value="MedecinId:"/>
                    <h:panelGroup>
                        <h:outputText value="#{patient.patient.medecinId}"/>
                        <h:panelGroup rendered="#{patient.patient.medecinId != null}">
                            <h:outputText value=" ("/>
                            <h:commandLink value="Show" action="#{medecins.detailSetup}">
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="patient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{medecins.editSetup}">
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="patient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{medecins.destroy}">
                                <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.currentMedecins" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient.medecinId][medecins.converter].jsfcrud_invoke}"/>
                                <f:param name="jsfcrud.relatedController" value="patient"/>
                                <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController"/>
                            </h:commandLink>
                            <h:outputText value=" )"/>
                        </h:panelGroup>
                    </h:panelGroup>

                    <h:outputText value="MedecinPatientList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty patient.patient.medecinPatientList}" value="(No Items)"/>
                        <h:dataTable value="#{patient.patient.medecinPatientList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty patient.patient.medecinPatientList}">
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
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{medecinPatient.editSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{medecinPatient.destroy}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>
                    <h:outputText value="RendezvousList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty patient.patient.rendezvousList}" value="(No Items)"/>
                        <h:dataTable value="#{patient.patient.rendezvousList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty patient.patient.rendezvousList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Medecin"/>
                                </f:facet>
                                <h:outputText value="#{item.medecin}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="DateHeure"/>
                                </f:facet>
                                <h:outputText value="#{item.dateHeure}">
                                    <f:convertDateTime pattern="MM/dd/yyyy HH:mm:ss" />
                                </h:outputText>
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
                                <h:commandLink value="Show" action="#{rendezvous.detailSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{rendezvous.editSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{rendezvous.destroy}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>
                    <h:outputText value="ConsultationList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty patient.patient.consultationList}" value="(No Items)"/>
                        <h:dataTable value="#{patient.patient.consultationList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty patient.patient.consultationList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Medecin"/>
                                </f:facet>
                                <h:outputText value="#{item.medecin}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="DateConsultation"/>
                                </f:facet>
                                <h:outputText value="#{item.dateConsultation}">
                                    <f:convertDateTime pattern="MM/dd/yyyy" />
                                </h:outputText>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Diagnostic"/>
                                </f:facet>
                                <h:outputText value="#{item.diagnostic}"/>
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
                                <h:commandLink value="Show" action="#{consultation.detailSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{consultation.editSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{consultation.destroy}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>
                    <h:outputText value="HospitalisationList:" />
                    <h:panelGroup>
                        <h:outputText rendered="#{empty patient.patient.hospitalisationList}" value="(No Items)"/>
                        <h:dataTable value="#{patient.patient.hospitalisationList}" var="item" 
                                     border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px" 
                                     rendered="#{not empty patient.patient.hospitalisationList}">
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Id"/>
                                </f:facet>
                                <h:outputText value="#{item.id}"/>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="DateEntree"/>
                                </f:facet>
                                <h:outputText value="#{item.dateEntree}">
                                    <f:convertDateTime pattern="MM/dd/yyyy" />
                                </h:outputText>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="DateSortie"/>
                                </f:facet>
                                <h:outputText value="#{item.dateSortie}">
                                    <f:convertDateTime pattern="MM/dd/yyyy" />
                                </h:outputText>
                            </h:column>
                            <h:column>
                                <f:facet name="header">
                                    <h:outputText value="Service"/>
                                </f:facet>
                                <h:outputText value="#{item.service}"/>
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
                                <h:commandLink value="Show" action="#{hospitalisation.detailSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Edit" action="#{hospitalisation.editSetup}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                                <h:outputText value=" "/>
                                <h:commandLink value="Destroy" action="#{hospitalisation.destroy}">
                                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                                    <f:param name="jsfcrud.relatedController" value="patient" />
                                    <f:param name="jsfcrud.relatedControllerType" value="sil3.jsp3.PatientController" />
                                </h:commandLink>
                            </h:column>
                        </h:dataTable>
                    </h:panelGroup>

                </h:panelGrid>
                <br />
                <h:commandLink action="#{patient.destroy}" value="Destroy">
                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <br />
                <h:commandLink action="#{patient.editSetup}" value="Edit">
                    <f:param name="jsfcrud.currentPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][patient.patient][patient.converter].jsfcrud_invoke}" />
                </h:commandLink>
                <br />
                <h:commandLink action="#{patient.createSetup}" value="New Patient" />
                <br />
                <h:commandLink action="#{patient.listSetup}" value="Show All Patient Items"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
