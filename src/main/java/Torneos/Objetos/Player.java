package Torneos.Objetos;

import lombok.Data;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;

/**
 * Clase que representa un jugador en el sistema de torneos MTG.
 * <p>
 * Contiene la información personal y de acceso del jugador,
 * incluyendo su nickname, email, puntos de ranking y rol de administrador.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@Data
public class Player implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    /** Identificador único del jugador en la base de datos. */
    private int id;

    /** Nombre real del jugador. */
    private String nombre;

    /** Correo electrónico del jugador. */
    private String email;

    /** Nombre de usuario único del jugador. */
    private String nickname;

    /** Puntos acumulados en el ranking de torneos. */
    private int puntosRanking;

    /** Fecha en la que el jugador se registró en el sistema. */
    private Date fechaRegistro;

    /** Indica si la cuenta del jugador está activa. */
    private boolean activo;

    /** Contraseña del jugador (almacenada como texto o hash). */
    private String password;

    /** Indica si el jugador tiene privilegios de administrador. */
    private boolean administrador;

    /**
     * Constructor vacío requerido por frameworks y Lombok.
     */
    public Player() {}

    /**
     * Setter para la fecha de registro usando {@link java.sql.Date}.
     *
     * @param fechaRegistro Fecha de registro en formato SQL.
     */
    public void setFechaRegistro(java.sql.Date fechaRegistro) {
    }

    /**
     * Constructor completo sin ID (para nuevos jugadores antes de persistir).
     *
     * @param nombre          Nombre real del jugador.
     * @param correoElectronico Correo electrónico del jugador.
     * @param nickname        Nombre de usuario único.
     * @param puntosRanking   Puntos iniciales en el ranking.
     * @param fechaRegistro   Fecha de registro.
     * @param activo          Estado de la cuenta.
     * @param password        Contraseña del jugador.
     * @param administrador   Indica si es administrador.
     */
    public Player(String nombre, String correoElectronico, String nickname, int puntosRanking,
                  Date fechaRegistro, boolean activo, String password, boolean administrador) {
        this.nombre = nombre;
        this.email = correoElectronico;
        this.nickname = nickname;
        this.puntosRanking = puntosRanking;
        this.fechaRegistro = fechaRegistro;
        this.activo = activo;
        this.password = password;
        this.administrador = administrador;
    }

    /**
     * Constructor completo con ID (para jugadores recuperados de la base de datos).
     *
     * @param id              Identificador único del jugador.
     * @param nombre          Nombre real del jugador.
     * @param correoElectronico Correo electrónico del jugador.
     * @param nickname        Nombre de usuario único.
     * @param puntosRanking   Puntos en el ranking.
     * @param fechaRegistro   Fecha de registro.
     * @param activo          Estado de la cuenta.
     * @param password        Contraseña del jugador.
     * @param administrador   Indica si es administrador.
     */
    public Player(int id, String nombre, String correoElectronico, String nickname, int puntosRanking,
                  Date fechaRegistro, boolean activo, String password, boolean administrador) {
        this.id = id;
        this.nombre = nombre;
        this.email = correoElectronico;
        this.nickname = nickname;
        this.puntosRanking = puntosRanking;
        this.fechaRegistro = fechaRegistro;
        this.activo = activo;
        this.password = password;
        this.administrador = administrador;
    }

    /**
     * Constructor sin fecha de registro.
     *
     * @param id              Identificador único del jugador.
     * @param nombre          Nombre real del jugador.
     * @param correoElectronico Correo electrónico del jugador.
     * @param nickname        Nombre de usuario único.
     * @param puntosRanking   Puntos en el ranking.
     * @param activo          Estado de la cuenta.
     * @param password        Contraseña del jugador.
     * @param administrador   Indica si es administrador.
     */
    public Player(int id, String nombre, String correoElectronico, String nickname, int puntosRanking,
                  boolean activo, String password, boolean administrador) {
        this.id = id;
        this.nombre = nombre;
        this.email = correoElectronico;
        this.nickname = nickname;
        this.puntosRanking = puntosRanking;
        this.activo = activo;
        this.password = password;
        this.administrador = administrador;
    }

    /**
     * Verifica si la contraseña proporcionada coincide con la del jugador.
     * <p>
     * Compara directamente el texto introducido con el campo password almacenado.
     * </p>
     *
     * @param passwordInput Contraseña introducida por el usuario.
     * @return {@code true} si la contraseña es correcta, {@code false} en caso contrario.
     */
    public boolean verificarPassword(String passwordInput) {
        return this.password.equals(passwordInput);
    }
}
