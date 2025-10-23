<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>Listing Hospitalisation Items</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>Listing Hospitalisation Items</h1>
            <h:form styleClass="jsfcrud_list_form">
                <h:outputText escape="false" value="(No Hospitalisation Items Found)<br />" rendered="#{hospitalisation.pagingInfo.itemCount == 0}" />
                <h:panelGroup rendered="#{hospitalisation.pagingInfo.itemCount > 0}">
                    <h:outputText value="Item #{hospitalisation.pagingInfo.firstItem + 1}..#{hospitalisation.pagingInfo.lastItem} of #{hospitalisation.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{hospitalisation.prev}" value="Previous #{hospitalisation.pagingInfo.batchSize}" rendered="#{hospitalisation.pagingInfo.firstItem >= hospitalisation.pagingInfo.batchSize}"/>&nbsp;
                    <h:commandLink action="#{hospitalisation.next}" value="Next #{hospitalisation.pagingInfo.batchSize}" rendered="#{hospitalisation.pagingInfo.lastItem + hospitalisation.pagingInfo.batchSize <= hospitalisation.pagingInfo.itemCount}"/>&nbsp;
                    <h:commandLink action="#{hospitalisation.next}" value="Remaining #{hospitalisation.pagingInfo.itemCount - hospitalisation.pagingInfo.lastItem}"
                                   rendered="#{hospitalisation.pagingInfo.lastItem < hospitalisation.pagingInfo.itemCount && hospitalisation.pagingInfo.lastItem + hospitalisation.pagingInfo.batchSize > hospitalisation.pagingInfo.itemCount}"/>
                    <h:dataTable value="#{hospitalisation.hospitalisationItems}" var="item" border="0" cellpadding="2" cellspacing="0" rowClasses="jsfcrud_odd_row,jsfcrud_even_row" rules="all" style="border:solid 1px">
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
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Edit" action="#{hospitalisation.editSetup}">
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                            <h:outputText value=" "/>
                            <h:commandLink value="Destroy" action="#{hospitalisation.destroy}">
                                <f:param name="jsfcrud.currentHospitalisation" value="#{jsfcrud_class['sil3.jsp3.util.JsfUtil'].jsfcrud_method['getAsConvertedString'][item][hospitalisation.converter].jsfcrud_invoke}"/>
                            </h:commandLink>
                        </h:column>

                    </h:dataTable>
                </h:panelGroup>
                <br />
                <h:commandLink action="#{hospitalisation.createSetup}" value="New Hospitalisation"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />


            </h:form>
        </body>
    </html>
</f:view>
