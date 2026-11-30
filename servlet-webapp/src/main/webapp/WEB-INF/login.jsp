<%--
Displays sign-in fields and any sign-in or registration feedback passed to
the page.
--%><%@ page contentType="text/html;charset=UTF-8" session="false" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Log in | BridgeLabz</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
<main>
    <h1>Log in</h1>
<%-- Show a confirmation after the registration route redirects back here. --%>    <p class="notice" role="status">${param.registered eq '1' ? 'Account created. You can now log in.' : ''}</p>
<%-- Show the error supplied by the login handler for this request. --%>    <p class="error" role="alert">${requestScope.errorMessage}</p>
<%-- Post the credentials to the login servlet for validation. --%>    <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
        <label for="user">Name</label>
        <input id="user" name="user" autocomplete="username" minlength="3" required>
        <label for="pwd">Password</label>
        <input id="pwd" name="pwd" type="password" autocomplete="current-password" required>
        <button type="submit">Log in</button>
    </form>
<%-- Link back to registration and the exercise menu. --%>    <nav aria-label="Account options">
        <a href="${pageContext.request.contextPath}/register">Create an account</a>
        <a href="${pageContext.request.contextPath}/">Back to exercises</a>
    </nav>
</main>
</body>
</html>
