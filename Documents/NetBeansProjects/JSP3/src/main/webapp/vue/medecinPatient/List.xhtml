<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing MedecinPatient Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing MedecinPatient Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No MedecinPatient Items Found)<br />" rendered="#{medecinPatient.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{medecinPatient.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{medecinPatient.pagingInfo.firstItem + 1}..#{medecinPatient.pagingInfo.lastItem} of #{medecinPatient.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{medecinPatient.prev}" value="Previous #{medecinPatient.pagingInfo.batchSize}" rendered="#{medecinPatient.pagingInfo.firstItem >= medecinPatient.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{medecinPatient.next}" value="Next #{medecinPatient.pagingInfo.batchSize}" rendered="#{medecinPatient.pagingInfo.lastItem + medecinPatient.pagingInfo.batchSize <= medecinPatient.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{medecinPatient.next}" value="Remaining #{medecinPatient.pagingInfo.itemCount - medecinPatient.pagingInfo.lastItem}"
                                   rendered="#{medecinPatient.pagingInfo.lastItem < medecinPatient.pagingInfo.itemCount && medecinPatient.pagingInfo.lastItem + medecinPatient.pagingInfo.batchSize > medecinPatient.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{medecinPatient.medecinPatientItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{medecinPatient.editSetup}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{medecinPatient.destroy}">
                                <f:param name="jsfcrud.currentMedecinPatient" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][medecinPatient.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{medecinPatient.createSetup}" value="New MedecinPatient"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
