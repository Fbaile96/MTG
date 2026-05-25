package Torneos.servlet;


import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import Torneos.Database.Database;
import Torneos.DAO.PlayerDAO;
import Torneos.Objetos.Player;




import javax.servlet.ServletException;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet que gestiona el inicio de sesión de los jugadores.
 * <p>
 * Procesa las credenciales enviadas por el formulario de login,
 * verifica su validez contra la base de datos y crea la sesión
 * del usuario si son correctas.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    /**
     * Procesa la petición POST del formulario de login.
     * <p>
     * Valida las credenciales del jugador y redirige al dashboard
     * si son correctas, o muestra un mensaje de error si no lo son.
     * </p>
     *
     * @param request  Objeto {@link HttpServletRequest} con los datos del formulario.
     * @param response Objeto {@link HttpServletResponse} para la respuesta HTTP.
     * @throws ServletException si ocurre un error en el procesamiento del servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nickname = request.getParameter("nickname");
        String password = request.getParameter("password");
        String mensaje = "";

        if (nickname == null || nickname.isEmpty() || password == null || password.isEmpty()) {
            mensaje = "Por favor, ingresa tanto el nombre de usuario como la contraseña.";
            request.setAttribute("mensaje", mensaje);
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        Database database = new Database();
        try {
            database.connect();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            mensaje = "Error al conectar con la base de datos. Por favor, intenta más tarde.";
            request.setAttribute("mensaje", mensaje);
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        PlayerDAO playerDAO = new PlayerDAO(database.getConexion());
        Player player = null;
        try {
            player = playerDAO.buscarPorNickname(nickname);
        } catch (SQLException e) {
            e.printStackTrace();
            mensaje = "Error al realizar la consulta. Por favor, intenta más tarde.";
            request.setAttribute("mensaje", mensaje);
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        if (player != null && player.verificarPassword(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("player", player);
            session.setAttribute("isAdmin", player.isAdministrador());
            response.sendRedirect("dashboard.jsp");
        } else {
            mensaje = "Nombre de usuario o contraseña incorrectos.";
            request.setAttribute("mensaje", mensaje);
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }

        try {
            database.disconect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}