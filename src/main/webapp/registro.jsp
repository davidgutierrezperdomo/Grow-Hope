<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Grow Hope</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
      <h1>Grow Hope</h1>    
      <ul>
        <li><a href="index.jsp">Inicio</a></li>        
      </ul>
    </header>
    <main>
        <form action="LoginServlet" method="POST">
            <h2>Iniciar Sesión</h2>
            <p>Ingresa tus credenciales para acceder al sistema.</p>

            <label for="cedula">Cédula o NIT:</label>
            <input type="text" id="cedula" name="cedula" required>

            <label for="password">Contraseña:</label>
            <input type="password" id="password" name="password" required>

            <button type="submit" style="margin-top: 20px;">Ingresar</button>
        </form>
    </main>
</body>
</html>