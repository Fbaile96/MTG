package Torneos.Objetos;

import lombok.Data;
import java.util.Date;

/**
 * Clase que representa un mazo (deck) de cartas de Magic: The Gathering.
 * <p>
 * Un deck pertenece a un jugador y contiene información sobre
 * su composición, número de cartas y porcentaje de tierras.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@Data
public class Deck {

    /** Identificador único del deck en la base de datos. */
    private int id;

    /** Nombre del deck. */
    private String nombre;

    /** Contenido o descripción de las cartas del deck. */
    private String contenido;

    /** Número total de cartas en el deck. */
    private int cartasTotales;

    /** Porcentaje de tierras en el deck (0-100). */
    private int porcentajeTierras;

    /** Fecha en la que se envió el deck. */
    private Date fechaEnvio;

    /** Indica si el deck es válido según las reglas del torneo. */
    private boolean valido;

    /** Identificador del jugador propietario del deck. */
    private int playerId;

    /** Nickname del jugador propietario del deck. */
    private String playerNickname;

    /**
     * Constructor completo con ID para decks recuperados de la base de datos.
     *
     * @param id                Identificador único del deck.
     * @param nombre            Nombre del deck.
     * @param contenido         Descripción del contenido.
     * @param cartasTotales     Número total de cartas.
     * @param porcentajeTierras Porcentaje de tierras.
     * @param fechaEnvio        Fecha de envío.
     * @param valido            Indica si es válido.
     */
    public Deck(int id, String nombre, String contenido, int cartasTotales, int porcentajeTierras,
                Date fechaEnvio, boolean valido) {
        this.id = id;
        this.nombre = nombre;
        this.contenido = contenido;
        this.cartasTotales = cartasTotales;
        this.porcentajeTierras = porcentajeTierras;
        this.fechaEnvio = fechaEnvio;
        this.valido = valido;
    }

    /**
     * Constructor sin ID para nuevos decks antes de persistir.
     *
     * @param nombre            Nombre del deck.
     * @param contenido         Descripción del contenido.
     * @param cartasTotales     Número total de cartas.
     * @param porcentajeTierras Porcentaje de tierras.
     * @param fechaEnvio        Fecha de envío.
     * @param valido            Indica si es válido.
     */
    public Deck(String nombre, String contenido, int cartasTotales, int porcentajeTierras,
                Date fechaEnvio, boolean valido) {
        this.nombre = nombre;
        this.contenido = contenido;
        this.cartasTotales = cartasTotales;
        this.porcentajeTierras = porcentajeTierras;
        this.fechaEnvio = fechaEnvio;
        this.valido = valido;
    }

    /**
     * Constructor vacío requerido por frameworks y Lombok.
     */
    public Deck() {}
}
