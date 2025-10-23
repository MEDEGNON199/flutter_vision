<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing Rendezvous Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing Rendezvous Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No Rendezvous Items Found)<br />" rendered="#{rendezvous.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{rendezvous.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{rendezvous.pagingInfo.firstItem + 1}..#{rendezvous.pagingInfo.lastItem} of #{rendezvous.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{rendezvous.prev}" value="Previous #{rendezvous.pagingInfo.batchSize}" rendered="#{rendezvous.pagingInfo.firstItem >= rendezvous.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{rendezvous.next}" value="Next #{rendezvous.pagingInfo.batchSize}" rendered="#{rendezvous.pagingInfo.lastItem + rendezvous.pagingInfo.batchSize <= rendezvous.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{rendezvous.next}" value="Remaining #{rendezvous.pagingInfo.itemCount - rendezvous.pagingInfo.lastItem}"
                                   rendered="#{rendezvous.pagingInfo.lastItem < rendezvous.pagingInfo.itemCount && rendezvous.pagingInfo.lastItem + rendezvous.pagingInfo.batchSize > rendezvous.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{rendezvous.rendezvousItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{rendezvous.editSetup}">
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{rendezvous.destroy}">
                                <f:param name="jsfcrud.currentRendezvous" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][rendezvous.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{rendezvous.createSetup}" value="New Rendezvous"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
