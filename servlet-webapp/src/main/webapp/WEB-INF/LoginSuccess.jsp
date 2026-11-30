<%--
Displays the successful login page using the name supplied by the servlet.
--%><%@ page contentType="text/html;charset=UTF-8" session="false" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Login successful | BridgeLabz</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
<main>
    <h1>Login successful</h1>
<%-- Read the name set by the servlet for this request. --%>    <p>Hello, ${requestScope.displayName}.</p>
    <a href="${pageContext.request.contextPath}/login.html">Back to login</a>
</main>
</body>
</html>
