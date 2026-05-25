package Torneos.Objetos;

import lombok.*;
import java.util.Date;

/**
 * Clase que representa un torneo de Magic: The Gathering.
 * <p>
 * Contiene toda la información de un torneo: nombre, formato, fechas,
 * premio, número máximo de jugadores y si es por invitación.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@Data
public class Tournament {

    /** Identificador único del torneo en la base de datos. */
    private int id;

    /** Nombre del torneo. */
    private String nombre;

    /** Formato del torneo (Standard, Modern, Legacy, etc.). */
    private String formato;

    /** Fecha de inicio del torneo. */
    private Date fechaInicio;

    /** Fecha de finalización del torneo. */
    private Date fechaFin;

    /** Premio económico del torneo en euros. */
    private float premio;

    /** Número máximo de jugadores permitidos en el torneo. */
    private int maxJugadores;

    /** Indica si el torneo es solo por invitación. */
    private boolean invitacion;

    /** Identificador de la ubicación donde se celebra el torneo. */
    private int ubicacion_id;

    /** Nombre de la ubicación donde se celebra el torneo. */
    private String ubicacionNombre;

    /**
     * Constructor con los datos principales del torneo, sin ID ni ubicación.
     *
     * @param nombre       Nombre del torneo.
     * @param formato      Formato de juego.
     * @param fechaInicio  Fecha de inicio.
     * @param fechaFin     Fecha de fin.
     * @param premio       Premio en euros.
     * @param maxJugadores Máximo de jugadores.
     * @param invitacion   Indica si es por invitación.
     */
    public Tournament(String nombre, String formato, Date fechaInicio, Date fechaFin,
                      double premio, int maxJugadores, boolean invitacion) {
        this.nombre = nombre;
        this.formato = formato;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.premio = (float) premio;
        this.maxJugadores = maxJugadores;
        this.invitacion = invitacion;
    }

    /**
     * Constructor vacío requerido por frameworks y Lombok.
     */
    public Tournament() {}

    /**
     * Constructor completo con todos los campos del torneo.
     *
     * @param id           Identificador único.
     * @param nombre       Nombre del torneo.
     * @param formato      Formato de juego.
     * @param fechaInicio  Fecha de inicio.
     * @param fechaFin     Fecha de fin.
     * @param premio       Premio en euros.
     * @param maxJugadores Máximo de jugadores.
     * @param invitacion   Indica si es por invitación.
     * @param ubicacion_id ID de la ubicación.
     */
    public Tournament(int id, String nombre, String formato, Date fechaInicio, Date fechaFin,
                      double premio, int maxJugadores, boolean invitacion, int ubicacion_id) {
        this.id = id;
        this.nombre = nombre;
        this.formato = formato;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.premio = (float) premio;
        this.maxJugadores = maxJugadores;
        this.invitacion = invitacion;
        this.ubicacion_id = ubicacion_id;
    }
}
