package Torneos.Objetos;

import lombok.Data;
import java.util.Date;

/**
 * Clase que representa una ubicación donde se celebran torneos MTG.
 * <p>
 * Puede ser una tienda especializada o cualquier otro local.
 * Contiene información de contacto, localización y precio de alquiler.
 * </p>
 *
 * @author Fbaile96
 * @version 1.0
 * @since 1.0
 */
@Data
public class Ubicacion {

    /** Identificador único de la ubicación en la base de datos. */
    private int id;

    /** Nombre del local o establecimiento. */
    private String nombre;

    /** Ciudad donde se encuentra la ubicación. */
    private String ciudad;

    /** Dirección completa de la ubicación. */
    private String direccion;

    /** Código postal de la ubicación. */
    private int codigoPostal;

    /** Precio de alquiler del local en euros. */
    private double precioAlquiler;

    /** Fecha en la que se registró la ubicación en el sistema. */
    private Date fechaRegistro;

    /** Indica si la ubicación es una tienda especializada de Magic. */
    private boolean esTienda;

    /**
     * Constructor vacío requerido por frameworks y Lombok.
     */
    public Ubicacion() {}

    /**
     * Constructor completo sin ID para nuevas ubicaciones antes de persistir.
     *
     * @param nombre         Nombre del local.
     * @param ciudad         Ciudad de la ubicación.
     * @param direccion      Dirección completa.
     * @param codigoPostal   Código postal.
     * @param precioAlquiler Precio de alquiler en euros.
     * @param fechaRegistro  Fecha de registro.
     * @param esTienda       Indica si es una tienda especializada.
     */
    public Ubicacion(String nombre, String ciudad, String direccion, int codigoPostal,
                     double precioAlquiler, Date fechaRegistro, boolean esTienda) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.codigoPostal = codigoPostal;
        this.precioAlquiler = precioAlquiler;
        this.fechaRegistro = fechaRegistro;
        this.esTienda = esTienda;
    }

    /**
     * Constructor completo con ID para ubicaciones recuperadas de la base de datos.
     *
     * @param id             Identificador único.
     * @param nombre         Nombre del local.
     * @param ciudad         Ciudad de la ubicación.
     * @param direccion      Dirección completa.
     * @param codigoPostal   Código postal.
     * @param precioAlquiler Precio de alquiler en euros.
     * @param esTienda       Indica si es una tienda especializada.
     */
    public Ubicacion(int id, String nombre, String ciudad, String direccion, int codigoPostal,
                     double precioAlquiler, boolean esTienda) {
        this.id = id;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.codigoPostal = codigoPostal;
        this.precioAlquiler = precioAlquiler;
        this.esTienda = esTienda;
    }
}
