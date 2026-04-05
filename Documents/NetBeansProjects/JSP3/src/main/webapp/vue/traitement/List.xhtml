<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing Traitement Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing Traitement Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No Traitement Items Found)<br />" rendered="#{traitement.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{traitement.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{traitement.pagingInfo.firstItem + 1}..#{traitement.pagingInfo.lastItem} of #{traitement.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{traitement.prev}" value="Previous #{traitement.pagingInfo.batchSize}" rendered="#{traitement.pagingInfo.firstItem >= traitement.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{traitement.next}" value="Next #{traitement.pagingInfo.batchSize}" rendered="#{traitement.pagingInfo.lastItem + traitement.pagingInfo.batchSize <= traitement.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{traitement.next}" value="Remaining #{traitement.pagingInfo.itemCount - traitement.pagingInfo.lastItem}"
                                   rendered="#{traitement.pagingInfo.lastItem < traitement.pagingInfo.itemCount && traitement.pagingInfo.lastItem + traitement.pagingInfo.batchSize > traitement.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{traitement.traitementItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{traitement.editSetup}">
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{traitement.destroy}">
                                <f:param name="jsfcrud.currentTraitement" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][traitement.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{traitement.createSetup}" value="New Traitement"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
