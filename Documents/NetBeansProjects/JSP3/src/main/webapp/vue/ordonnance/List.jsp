<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing Ordonnance Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing Ordonnance Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No Ordonnance Items Found)<br />" rendered="#{ordonnance.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{ordonnance.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{ordonnance.pagingInfo.firstItem + 1}..#{ordonnance.pagingInfo.lastItem} of #{ordonnance.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{ordonnance.prev}" value="Previous #{ordonnance.pagingInfo.batchSize}" rendered="#{ordonnance.pagingInfo.firstItem >= ordonnance.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{ordonnance.next}" value="Next #{ordonnance.pagingInfo.batchSize}" rendered="#{ordonnance.pagingInfo.lastItem + ordonnance.pagingInfo.batchSize <= ordonnance.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{ordonnance.next}" value="Remaining #{ordonnance.pagingInfo.itemCount - ordonnance.pagingInfo.lastItem}"
                                   rendered="#{ordonnance.pagingInfo.lastItem < ordonnance.pagingInfo.itemCount && ordonnance.pagingInfo.lastItem + ordonnance.pagingInfo.batchSize > ordonnance.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{ordonnance.ordonnanceItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{ordonnance.editSetup}">
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{ordonnance.destroy}">
                                <f:param name="jsfcrud.currentOrdonnance" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][ordonnance.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{ordonnance.createSetup}" value="New Ordonnance"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
