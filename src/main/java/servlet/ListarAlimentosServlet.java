package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ListarAlimentosServlet")
public class ListarAlimentosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. Validar Seguridad: Nos aseguramos de que haya una sesión activa
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("cedula") == null) {
            response.sendRedirect("registro.jsp?error=acceso_denegado");
            return;
        }

        // Tomamos la cédula del supermercado que inició sesión
        String cedulaTienda = (String) session.getAttribute("cedula");
        List<Map<String, String>> listaAlimentos = new ArrayList<>();

        try (Connection con = DbUtil.getConnection()) {
            // 2. Buscamos SOLO los alimentos registrados por esta tienda específica
            String sql = "SELECT id, categoria, nombre, cantidad, fecha_vencimiento FROM registro_productos WHERE registrado_por = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cedulaTienda);
            
            ResultSet rs = ps.executeQuery();

            // 3. Empacamos los resultados en la lista
            while (rs.next()) {
                Map<String, String> alimento = new HashMap<>();
                alimento.put("id", rs.getString("id"));
                alimento.put("categoria", rs.getString("categoria"));
                alimento.put("nombre", rs.getString("nombre"));
                alimento.put("cantidad", rs.getString("cantidad"));
                alimento.put("fecha_vencimiento", rs.getString("fecha_vencimiento"));
                listaAlimentos.add(alimento);
            }

            // 4. Enviamos la lista al formulario de la tienda
            request.setAttribute("alimentos", listaAlimentos);
            request.getRequestDispatcher("formularioAlimentos.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("Error al cargar el inventario: " + e.getMessage());
        }
    }
}