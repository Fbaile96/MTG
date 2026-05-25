package Torneos.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet que gestiona el cierre de sesión de los jugadores.
 * <p>
 * Invalida la sesión HTTP activa del usuario y redirige
 * a la página principal de la aplicación.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    /**
     * Procesa la petición GET para cerrar la sesión del usuario.
     * <p>
     * Invalida la sesión actual y redirige al usuario
     * a la página de inicio de la aplicación.
     * </p>
     *
     * @param request  Objeto {@link HttpServletRequest} con la petición HTTP.
     * @param response Objeto {@link HttpServletResponse} para la respuesta HTTP.
     * @throws ServletException si ocurre un error en el procesamiento del servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession currentSession = request.getSession();
        currentSession.invalidate();
        response.sendRedirect("/MTG");
    }
}