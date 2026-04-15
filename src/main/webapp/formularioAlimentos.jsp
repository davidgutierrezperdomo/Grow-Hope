<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel Supermercado - Grow Hope</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
      <h1>Panel de Supermercado</h1>    
      <ul>
        <li><a href="LogoutServlet">Cerrar Sesión</a></li>        
      </ul>
    </header>
    <main>
        <form action="RegistrarAlimentoServlet" method="POST">
            <h2>Registro de Alimentos a Donar</h2>
            <p>Complete los datos del producto para el inventario de GrowHope.</p>

            <label for="categoria">Categoría:</label>
            <select id="categoria" name="categoria" required>
                <option value="Granos y Cereales">Granos y Cereales</option>
                <option value="Lácteos">Lácteos</option>
                <option value="Frutas y Verduras">Frutas y Verduras</option>
                <option value="Cárnicos">Cárnicos</option>
                <option value="No Perecederos">No Perecederos</option>
            </select>

            <label for="nombre">Nombre del Producto:</label>
            <input type="text" id="nombre" name="nombre" placeholder="Ej. Arroz, Leche, Manzanas" required>

            <label for="cantidad">Cantidad (Unidades/Kg):</label>
            <input type="number" id="cantidad" name="cantidad" required>

            <label for="fecha_vencimiento">Fecha de Vencimiento:</label>
            <input type="date" id="fecha_vencimiento" name="fecha_vencimiento" required>

            <button type="submit" style="margin-top: 20px;">Registrar Producto</button>
        </form>
        <%@ page import="java.util.List, java.util.Map" %>

	<section style="margin-top: 40px;">
	    <h2>Mi Inventario de Donaciones</h2>
	    <p style="text-align: center;">Lista de alimentos que has registrado en la plataforma.</p>
	    
	    <div style="text-align: right; margin-bottom: 15px;">
	        <a href="ListarAlimentosServlet" style="background-color: var(--verde-principal); color: white; padding: 10px 15px; text-decoration: none; border-radius: 8px; font-weight: 600;">Actualizar Inventario</a>
	    </div>
	
	    <div class="admin-table-container">
	        <table class="admin-table">
	            <thead>
	                <tr>
	                    <th>Categoría</th>
	                    <th>Producto</th>
	                    <th>Cantidad</th>
	                    <th>Fecha Vencimiento</th>
	                </tr>
	            </thead>
	            <tbody>
	                <% 
	                    // Recuperamos la lista de alimentos enviada por el Servlet
	                    List<Map<String, String>> alimentos = (List<Map<String, String>>) request.getAttribute("alimentos");
	                    
	                    if (alimentos != null && !alimentos.isEmpty()) {
	                        for (Map<String, String> p : alimentos) {
	                %>
	                <tr>
	                    <td><%= p.get("categoria") %></td>
	                    <td><%= p.get("nombre") %></td>
	                    <td><%= p.get("cantidad") %></td>
	                    <td><%= p.get("fecha_vencimiento") %></td>
	                </tr>
	                <% 
	                        }
	                    } else {
	                %>
	                <tr>
	                    <td colspan="4" style="text-align: center;">
	                        Aún no has registrado alimentos o necesitas actualizar. Haz clic en "Actualizar Inventario".
	                    </td>
	                </tr>
	                <% } %>
	            </tbody>
	        </table>
	    </div>
	</section>
    </main>
</body>
</html>