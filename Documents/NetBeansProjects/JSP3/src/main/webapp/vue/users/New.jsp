<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsf/core" prefix="f" %>
<%@taglib uri="http://java.sun.com/jsf/html" prefix="h" %>
<f:view>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
            <title>New Users</title>
            <link rel="stylesheet" type="text/css" href="/JSP3-1.0-SNAPSHOT/" />
        </head>
        <body>
            <h:panelGroup id="messagePanel" layout="block">
                <h:messages errorStyle="color: red" infoStyle="color: green" layout="table"/>
            </h:panelGroup>
            <h1>New Users</h1>
            <h:form>
                <h:inputHidden id="validateCreateField" validator="#{users.validateCreate}" value="value"/>
                <h:panelGrid columns="2">
                    <h:outputText value="Username:"/>
                    <h:inputText id="username" value="#{users.users.username}" title="Username" required="true" requiredMessage="The username field is required." />
                    <h:outputText value="Password:"/>
                    <h:inputText id="password" value="#{users.users.password}" title="Password" required="true" requiredMessage="The password field is required." />
                    <h:outputText value="Role:"/>
                    <h:inputText id="role" value="#{users.users.role}" title="Role" required="true" requiredMessage="The role field is required." />

                </h:panelGrid>
                <br />
                <h:commandLink action="#{users.create}" value="Create"/>
                <br />
                <br />
                <h:commandLink action="#{users.listSetup}" value="Show All Users Items" immediate="true"/>
                <br />
                <br />
                <h:commandLink value="Index" action="welcome" immediate="true" />

            </h:form>
        </body>
    </html>
</f:view>
