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

@WebServlet("/GestionUsuariosServlet")
public class GestionUsuariosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Usamos doGet para poder cargar la lista al entrar a la página y para los botones de eliminar
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. Validar Seguridad: ¡Solo los administradores pueden estar aquí!
        HttpSession session = request.getSession(false);
        if (session == null || !"Administrador".equals(session.getAttribute("rolUsuario"))) {
            response.sendRedirect("registro.jsp?error=acceso_denegado");
            return;
        }

        // 2. Revisar qué acción pidió el Admin (si no pide nada, por defecto listamos)
        String accion = request.getParameter("accion");

        if (accion != null && accion.equals("eliminar")) {
            eliminarUsuario(request, response);
        } else {
            listarUsuarios(request, response);
        }
    }

    // ==========================================
    // FUNCIÓN A: LISTAR USUARIOS
    // ==========================================
    private void listarUsuarios(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Map<String, String>> listaUsuarios = new ArrayList<>();

        try (Connection con = DbUtil.getConnection()) {
            String sql = "SELECT cedula, nombre, apellido, telefono FROM registro_usuarios_sistema";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // Guardamos cada usuario en un "Diccionario" (Map) para mandarlo fácil al HTML
                Map<String, String> usuario = new HashMap<>();
                usuario.put("cedula", rs.getString("cedula"));
                usuario.put("nombre", rs.getString("nombre"));
                usuario.put("apellido", rs.getString("apellido"));
                usuario.put("telefono", rs.getString("telefono"));
                listaUsuarios.add(usuario);
            }

            // 3. Empacamos la lista y enviamos al Administrador a su panel
            request.setAttribute("usuarios", listaUsuarios);
            // OJO: Ajusta este nombre si tu panel de admin se llama diferente
            request.getRequestDispatcher("formularioAdmin.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("Error al cargar la lista: " + e.getMessage());
        }
    }

    // ==========================================
    // FUNCIÓN B: ELIMINAR USUARIOS (El modo Dios)
    // ==========================================
    private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String cedulaEliminar = request.getParameter("cedula");

        try (Connection con = DbUtil.getConnection()) {
            // REGLA DE ORO EN SQL: Para borrar a un usuario, primero debes borrar lo que depende de él (Llaves Foráneas)
            
            // 1. Borrar sus productos (Si es un supermercado, no podemos borrarlo si tiene manzanas registradas)
            PreparedStatement psProductos = con.prepareStatement("DELETE FROM registro_productos WHERE registrado_por = ?");
            psProductos.setString(1, cedulaEliminar);
            psProductos.executeUpdate();

            // 2. Borrar sus accesos de login
            PreparedStatement psLoginS = con.prepareStatement("DELETE FROM login_supermercado WHERE id = ?");
            psLoginS.setString(1, cedulaEliminar);
            psLoginS.executeUpdate();

            PreparedStatement psLoginA = con.prepareStatement("DELETE FROM login_admin WHERE id = ?");
            psLoginA.setString(1, cedulaEliminar);
            psLoginA.executeUpdate();

            // 3. Finalmente, borrarlo de la base principal
            PreparedStatement psMadre = con.prepareStatement("DELETE FROM registro_usuarios_sistema WHERE cedula = ?");
            psMadre.setString(1, cedulaEliminar);
            psMadre.executeUpdate();

            // Recargar la página actualizando la lista
            response.sendRedirect("GestionUsuariosServlet?msg=eliminado");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("GestionUsuariosServlet?msg=error_eliminar");
        }
    }
}