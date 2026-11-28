<%@ page contentType="text/html;charset=UTF-8" session="false" %>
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
    <p class="error" role="alert">${requestScope.errorMessage}</p>
    <form action="${pageContext.request.contextPath}/LoginServlet" method="post">
        <label for="user">Name</label>
        <input id="user" name="user" autocomplete="username" minlength="3" required>
        <label for="pwd">Password</label>
        <input id="pwd" name="pwd" type="password" autocomplete="current-password" required>
        <button type="submit">Log in</button>
    </form>
    <a href="${pageContext.request.contextPath}/">Back to exercises</a>
</main>
</body>
</html>
