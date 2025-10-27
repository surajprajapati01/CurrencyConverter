<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Currency Converter</title>
    <link rel="stylesheet" href="register.css">
</head>
<body>
    <div class="container">
        <h2>Register</h2>
        <form action="${pageContext.request.contextPath}/register" method="post">
            <label>Username:</label>
            <input type="text" name="username" placeholder="Enter Username" required>

            <label>Email:</label>
            <input type="email" name="email" placeholder="Enter Email" required>

            <label>Password:</label>
            <input type="password" name="password" placeholder="Enter Password" required>

            <button type="submit">Register</button>
            
        </form>
        <p>Already have an account? <a href="login.jsp">Login</a></p>
    </div>
</body>
</html>
