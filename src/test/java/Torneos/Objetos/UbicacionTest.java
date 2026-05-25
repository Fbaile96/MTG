package Torneos.Objetos;

import org.junit.jupiter.api.*;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Ubicacion}.
 * Verifica la correcta creación y atributos de una ubicación.
 */
class UbicacionTest {

    private Ubicacion ubicacion;

    @BeforeEach
    void setUp() {
        ubicacion = new Ubicacion(1, "Magic Store Zaragoza", "Zaragoza",
                "Calle Mayor 10", 50001, 150.0, true);
    }

    // ──────────────── CONSTRUCTORES ────────────────

    @Test
    @DisplayName("Constructor con ID asigna todos los campos correctamente")
    void testConstructorConId() {
        assertEquals(1, ubicacion.getId());
        assertEquals("Magic Store Zaragoza", ubicacion.getNombre());
        assertEquals("Zaragoza", ubicacion.getCiudad());
        assertEquals("Calle Mayor 10", ubicacion.getDireccion());
        assertEquals(50001, ubicacion.getCodigoPostal());
        assertEquals(150.0, ubicacion.getPrecioAlquiler(), 0.01);
        assertTrue(ubicacion.isEsTienda());
    }

    @Test
    @DisplayName("Constructor sin ID asigna campos principales")
    void testConstructorSinId() {
        Ubicacion u = new Ubicacion("Local B", "Madrid", "Calle Sol 5",
                28001, 200.0, new Date(), false);
        assertEquals(0, u.getId());
        assertEquals("Local B", u.getNombre());
        assertFalse(u.isEsTienda());
    }

    @Test
    @DisplayName("Constructor vacío crea objeto con valores por defecto")
    void testConstructorVacio() {
        Ubicacion u = new Ubicacion();
        assertEquals(0, u.getId());
        assertNull(u.getNombre());
    }

    // ──────────────── SETTERS / GETTERS ────────────────

    @Test
    @DisplayName("setNombre actualiza el nombre de la ubicación")
    void testSetNombre() {
        ubicacion.setNombre("Nuevo Local");
        assertEquals("Nuevo Local", ubicacion.getNombre());
    }

    @Test
    @DisplayName("setCiudad actualiza la ciudad")
    void testSetCiudad() {
        ubicacion.setCiudad("Barcelona");
        assertEquals("Barcelona", ubicacion.getCiudad());
    }

    @Test
    @DisplayName("setDireccion actualiza la dirección")
    void testSetDireccion() {
        ubicacion.setDireccion("Avenida Nueva 20");
        assertEquals("Avenida Nueva 20", ubicacion.getDireccion());
    }

    @Test
    @DisplayName("setCodigoPostal actualiza el código postal")
    void testSetCodigoPostal() {
        ubicacion.setCodigoPostal(28080);
        assertEquals(28080, ubicacion.getCodigoPostal());
    }

    @Test
    @DisplayName("setPrecioAlquiler actualiza el precio")
    void testSetPrecioAlquiler() {
        ubicacion.setPrecioAlquiler(300.0);
        assertEquals(300.0, ubicacion.getPrecioAlquiler(), 0.01);
    }

    @Test
    @DisplayName("setEsTienda actualiza el flag de tienda")
    void testSetEsTienda() {
        ubicacion.setEsTienda(false);
        assertFalse(ubicacion.isEsTienda());
    }

    // ──────────────── VALIDACIONES DE NEGOCIO ────────────────

    @Test
    @DisplayName("El nombre de la ubicación no debe ser nulo")
    void testNombreNoNulo() {
        assertNotNull(ubicacion.getNombre());
    }

    @Test
    @DisplayName("El precio de alquiler no debe ser negativo")
    void testPrecioAlquilerNoNegativo() {
        assertTrue(ubicacion.getPrecioAlquiler() >= 0);
    }

    @Test
    @DisplayName("La ciudad no debe ser nula")
    void testCiudadNoNula() {
        assertNotNull(ubicacion.getCiudad());
    }

    @Test
    @DisplayName("El código postal debe ser positivo")
    void testCodigoPostalPositivo() {
        assertTrue(ubicacion.getCodigoPostal() > 0);
    }
}
