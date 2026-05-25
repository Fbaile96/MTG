package Torneos.Database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Clase que gestiona la conexión con la base de datos MariaDB.
 * <p>
 * Las credenciales se cargan desde el archivo {@code db.properties}
 * ubicado en {@code src/main/resources/}, que no se incluye en el
 * repositorio por motivos de seguridad.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
public class Database {

    /** Conexión activa con la base de datos. */
    private Connection conexion;

    /**
     * Establece la conexión con la base de datos.
     * <p>
     * Lee las credenciales desde el archivo {@code db.properties}.
     * </p>
     *
     * @throws ClassNotFoundException si el driver de MariaDB no está disponible.
     * @throws SQLException           si ocurre un error al conectar.
     */
    public void connect() throws ClassNotFoundException, SQLException {
        try {
            Properties props = new Properties();
            InputStream input = getClass().getClassLoader()
                    .getResourceAsStream("db.properties");

            if (input == null) {
                throw new SQLException("No se encontró el archivo db.properties");
            }

            props.load(input);

            String url      = props.getProperty("db.url");
            String user     = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            Class.forName("org.mariadb.jdbc.Driver");
            conexion = DriverManager.getConnection(url, user, password);

        } catch (IOException e) {
            throw new SQLException("Error al leer db.properties: " + e.getMessage(), e);
        } catch (SQLException | ClassNotFoundException e) {
            throw new SQLException("Error al conectar con la base de datos: " + e.getMessage(), e);
        }
    }

    /**
     * Cierra la conexión activa con la base de datos.
     *
     * @throws SQLException si ocurre un error al cerrar la conexión.
     */
    public void disconect() throws SQLException {
        if (conexion != null && !conexion.isClosed()) {
            conexion.close();
        }
    }

    /**
     * Devuelve la conexión activa con la base de datos.
     *
     * @return objeto {@link Connection} con la conexión activa.
     */
    public Connection getConexion() {
        return conexion;
    }
}