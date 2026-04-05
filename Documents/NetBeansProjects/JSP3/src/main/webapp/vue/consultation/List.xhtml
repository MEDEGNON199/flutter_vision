<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing Consultation Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing Consultation Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No Consultation Items Found)<br />" rendered="#{consultation.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{consultation.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{consultation.pagingInfo.firstItem + 1}..#{consultation.pagingInfo.lastItem} of #{consultation.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{consultation.prev}" value="Previous #{consultation.pagingInfo.batchSize}" rendered="#{consultation.pagingInfo.firstItem >= consultation.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{consultation.next}" value="Next #{consultation.pagingInfo.batchSize}" rendered="#{consultation.pagingInfo.lastItem + consultation.pagingInfo.batchSize <= consultation.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{consultation.next}" value="Remaining #{consultation.pagingInfo.itemCount - consultation.pagingInfo.lastItem}"
                                   rendered="#{consultation.pagingInfo.lastItem < consultation.pagingInfo.itemCount && consultation.pagingInfo.lastItem + consultation.pagingInfo.batchSize > consultation.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{consultation.consultationItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{consultation.editSetup}">
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{consultation.destroy}">
                                <f:param name="jsfcrud.currentConsultation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][consultation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{consultation.createSetup}" value="New Consultation"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
