<%--
Displays the account registration form, validation hints, and any error
returned by the servlet.
--%><%@ page contentType="text/html;charset=UTF-8" session="false" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Create an account | BridgeLabz</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
<main>
    <h1>Create an account</h1>
<%-- Show the registration error supplied for this request. --%>    <p class="error" role="alert">${requestScope.errorMessage}</p>
<%-- Post the account details back to the registration handler. --%>    <form action="${pageContext.request.contextPath}/register" method="post">
        <label for="user">Name</label>
        <input id="user" name="user" autocomplete="username" minlength="3" aria-describedby="name-rule" required>
<%-- Explain the name requirement next to its input. --%>        <small id="name-rule">Start with an uppercase letter and use at least 3 characters.</small>
        <label for="pwd">Password</label>
        <input id="pwd" name="pwd" type="password" autocomplete="new-password" minlength="8" aria-describedby="password-rule" required>
<%-- Explain the password rules applied during registration. --%>        <small id="password-rule">Use at least 8 characters with an uppercase letter, a digit, and exactly one punctuation mark or symbol.</small>
        <button type="submit">Create account</button>
    </form>
    <a href="${pageContext.request.contextPath}/login.html">Back to login</a>
</main>
</body>
</html>
