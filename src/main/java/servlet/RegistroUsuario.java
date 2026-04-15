package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegistroUsuarioSistema")
public class RegistroUsuario extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Datos personales
        String cedula = request.getParameter("cedula");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String telefono = request.getParameter("telefono");
        
        // 2. Datos de acceso (Te recomiendo que en tu HTML el input se llame name="password")
        String password = request.getParameter("password"); 
        
        // 3. El Rol para saber en qué tabla de login guardarlo ("admin" o "tienda")
        String tipo = request.getParameter("tipo"); 

        try (Connection con = DbUtil.getConnection()) {
            
            // --- PASO A: Guardar en la tabla madre ---
            String sqlMadre = "INSERT INTO registro_usuarios_sistema (cedula, nombre, apellido, contraseña, telefono) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps1 = con.prepareStatement(sqlMadre);
            ps1.setString(1, cedula);
            ps1.setString(2, nombre);
            ps1.setString(3, apellido);
            ps1.setString(4, password); // Guardamos el password también aquí, como lo pide tu tabla
            ps1.setString(5, telefono);
            ps1.executeUpdate();

            // --- PASO B: Conectar con el Login para que puedan entrar ---
            if (tipo != null && password != null) {
                String sqlLogin = "";
                
                if (tipo.equals("admin")) {
                    sqlLogin = "INSERT INTO login_admin (id, password) VALUES (?, ?)";
                } else if (tipo.equals("tienda")) {
                    sqlLogin = "INSERT INTO login_supermercado (id, password) VALUES (?, ?)";
                }
                
                if (!sqlLogin.isEmpty()) {
                    PreparedStatement ps2 = con.prepareStatement(sqlLogin);
                    ps2.setString(1, cedula); 
                    ps2.setString(2, password);
                    ps2.executeUpdate(); 
                }
            }
            
            // 4. Redirigir a tu vista de login (según tu Project Explorer, creo que es registro.jsp)
            response.sendRedirect("registro.jsp?msg=exito");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("registro.jsp?msg=error_bd");
        }
    }
}