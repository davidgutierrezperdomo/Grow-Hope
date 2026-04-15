package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// ¡Esta línea es la que conecta tu JSP con este código!
@WebServlet("/LoginServlet")
public class LogIn extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. Recibimos los datos del JSP
        String id = request.getParameter("cedula");
        String password = request.getParameter("password");

        try (Connection con = DbUtil.getConnection()) { // Asegúrate de que tu clase de conexión se llame DbUtil
            
            // 2. Primero verificamos si el usuario es un ADMINISTRADOR
            String sqlAdmin = "SELECT * FROM login_admin WHERE id = ? AND password = ?";
            PreparedStatement psAdmin = con.prepareStatement(sqlAdmin);
            psAdmin.setString(1, id);
            psAdmin.setString(2, password);
            ResultSet rsAdmin = psAdmin.executeQuery();

            if (rsAdmin.next()) {
                // Es Admin: Creamos la sesión y lo mandamos a su panel
                HttpSession session = request.getSession();
                session.setAttribute("cedula", id);
                session.setAttribute("rol", "Administrador");
                
                // Lo enviamos a la vista de Admin
                response.sendRedirect("formularioAdmin.jsp");
                return; // Detenemos la ejecución aquí
            }

            // 3. Si no es Admin, verificamos si es un SUPERMERCADO
            String sqlSuper = "SELECT * FROM login_supermercado WHERE id = ? AND password = ?";
            PreparedStatement psSuper = con.prepareStatement(sqlSuper);
            psSuper.setString(1, id);
            psSuper.setString(2, password);
            ResultSet rsSuper = psSuper.executeQuery();

            if (rsSuper.next()) {
                // Es Supermercado: Creamos la sesión y lo mandamos a su panel
                HttpSession session = request.getSession();
                session.setAttribute("cedula", id);
                session.setAttribute("rol", "Supermercado");
                
                // Lo enviamos directo al Servlet de inventario para que vea su tabla llena
                response.sendRedirect("ListarAlimentosServlet");
                return;
            }

            // 4. Si no está en ninguna de las dos tablas, las credenciales son incorrectas
            response.sendRedirect("registro.jsp?error=credenciales");

        } catch (Exception e) {
            e.printStackTrace();
            // Si la base de datos falla, mostramos el error en pantalla
            response.getWriter().println("Error en el servidor: " + e.getMessage());
        }
    }
}