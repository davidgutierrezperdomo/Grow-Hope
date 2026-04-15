<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - Grow Hope</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
      <h1>Panel Administrativo</h1>    
      <ul>
        <li><a href="GestionUsuariosServlet">Refrescar Lista</a></li>
        <li><a href="LogoutServlet" style="color: #e53935; font-weight: bold;">Cerrar Sesión</a></li>        
      </ul>
    </header>
    <main>
        
        <% String msg = request.getParameter("msg"); 
           if("eliminado".equals(msg)) { %>
            <p style="color: #4CAF50; text-align: center; font-weight: bold;">✅ Usuario eliminado correctamente.</p>
        <% } %>

        <section>
            <form action="RegistroUsuarioSistema" method="POST">
                <h2>Registrar Nuevo Actor</h2>
                
                <label for="rol">Asignar Rol:</label>
                <select id="rol" name="tipo">
                    <option value="tienda">Supermercado / Aliado</option>
                    <option value="admin">Administrador GrowHope</option>
                </select>

                <label>Cédula o NIT:</label> <input type="text" name="cedula" required>
                <label>Nombre:</label> <input type="text" name="nombre" required>
                <label>Apellido (Opcional para tiendas):</label> <input type="text" name="apellido">
                <label>Número de Contacto:</label> <input type="text" name="telefono" required>
                
                <label>Contraseña:</label> 
                <input type="password" name="password" required>

                <button type="submit" style="margin-top: 15px;">Registrar en Sistema</button>
            </form>
        </section>

        <section style="margin-top: 40px;">
            <h2>Gestión de Usuarios</h2>
            
            <form action="GestionUsuariosServlet" method="GET" style="display: flex; gap: 10px; margin-bottom: 20px; box-shadow: none; padding: 0;">
                <input type="hidden" name="accion" value="buscar">
                <input type="text" name="busqueda_cedula" placeholder="Buscar por Cédula/NIT..." style="flex: 1;">
                <button type="submit" style="width: auto; margin-top: 0;">Buscar</button>
            </form>

            <table class="admin-table">
                <thead>
                    <tr>
                        <th>Cédula/NIT</th>
                        <th>Nombre / Apellido</th>
                        <th>Contacto</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        // Inyectamos la lista que nos manda GestionUsuariosServlet
                        List<Map<String, String>> usuarios = (List<Map<String, String>>) request.getAttribute("usuarios");
                        
                        if (usuarios != null && !usuarios.isEmpty()) {
                            for (Map<String, String> u : usuarios) {
                    %>
                    <tr>
                        <td><%= u.get("cedula") %></td>
                        <td><%= u.get("nombre") %> <%= u.get("apellido") %></td>
                        <td><%= u.get("telefono") %></td>
                        <td>
                            <a href="GestionUsuariosServlet?accion=eliminar&cedula=<%= u.get("cedula") %>" class="btn-delete" onclick="return confirm('¿Seguro que deseas eliminar el usuario <%= u.get("nombre") %>?');">🗑️ Borrar</a>
                        </td>
                    </tr>
                    <% 
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="4" style="text-align: center;">No hay usuarios. Haz clic en "Refrescar Lista" arriba.</td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </section>
    </main>
</body>
</html>