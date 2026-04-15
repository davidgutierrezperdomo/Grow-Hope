package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Buscamos la sesión actual del usuario (el 'false' significa que no cree una nueva si no existe)
        HttpSession session = request.getSession(false);
        
        // 2. Si hay una sesión activa, la destruimos por completo
        if (session != null) {
            session.invalidate(); 
        }
        
        // 3. Lo devolvemos a la pantalla principal de registro/login
        // (Ajusta "registro.jsp" si tu página de inicio de sesión tiene otro nombre)
        response.sendRedirect("registro.jsp?msg=logout");
    }
}