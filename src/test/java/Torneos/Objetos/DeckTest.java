package Torneos.Objetos;

import org.junit.jupiter.api.*;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Deck}.
 * Verifica la correcta creación y atributos de un mazo de cartas.
 */
class DeckTest {

    private Deck deck;

    @BeforeEach
    void setUp() {
        deck = new Deck(1, "Deck Rojo", "Lightning Bolt x4, Mountain x20...",
                60, 33, new Date(), true);
        deck.setPlayerId(1);
        deck.setPlayerNickname("CarlosG");
    }

    // ──────────────── CONSTRUCTORES ────────────────

    @Test
    @DisplayName("Constructor con ID asigna todos los campos")
    void testConstructorConId() {
        assertEquals(1, deck.getId());
        assertEquals("Deck Rojo", deck.getNombre());
        assertEquals(60, deck.getCartasTotales());
        assertEquals(33, deck.getPorcentajeTierras());
        assertTrue(deck.isValido());
    }

    @Test
    @DisplayName("Constructor sin ID no asigna ID")
    void testConstructorSinId() {
        Deck d = new Deck("Deck Azul", "Counterspell x4...", 60, 25, new Date(), true);
        assertEquals(0, d.getId());
        assertEquals("Deck Azul", d.getNombre());
    }

    @Test
    @DisplayName("Constructor vacío crea objeto con valores por defecto")
    void testConstructorVacio() {
        Deck d = new Deck();
        assertEquals(0, d.getId());
        assertNull(d.getNombre());
    }

    // ──────────────── SETTERS / GETTERS ────────────────

    @Test
    @DisplayName("setNombre actualiza el nombre del deck")
    void testSetNombre() {
        deck.setNombre("Deck Verde");
        assertEquals("Deck Verde", deck.getNombre());
    }

    @Test
    @DisplayName("setCartasTotales actualiza el número de cartas")
    void testSetCartasTotales() {
        deck.setCartasTotales(75);
        assertEquals(75, deck.getCartasTotales());
    }

    @Test
    @DisplayName("setPorcentajeTierras actualiza el porcentaje")
    void testSetPorcentajeTierras() {
        deck.setPorcentajeTierras(40);
        assertEquals(40, deck.getPorcentajeTierras());
    }

    @Test
    @DisplayName("setValido actualiza la validez del deck")
    void testSetValido() {
        deck.setValido(false);
        assertFalse(deck.isValido());
    }

    @Test
    @DisplayName("setPlayerId asigna el jugador propietario")
    void testSetPlayerId() {
        deck.setPlayerId(5);
        assertEquals(5, deck.getPlayerId());
    }

    @Test
    @DisplayName("setPlayerNickname asigna el nickname del jugador")
    void testSetPlayerNickname() {
        deck.setPlayerNickname("NuevoJugador");
        assertEquals("NuevoJugador", deck.getPlayerNickname());
    }

    // ──────────────── VALIDACIONES DE NEGOCIO ────────────────

    @Test
    @DisplayName("El nombre del deck no debe ser nulo")
    void testNombreNoNulo() {
        assertNotNull(deck.getNombre());
    }

    @Test
    @DisplayName("El número de cartas debe ser positivo")
    void testCartasTotalesPositivo() {
        assertTrue(deck.getCartasTotales() > 0);
    }

    @Test
    @DisplayName("El porcentaje de tierras debe estar entre 0 y 100")
    void testPorcentajeTierrasRango() {
        assertTrue(deck.getPorcentajeTierras() >= 0 && deck.getPorcentajeTierras() <= 100);
    }

    @Test
    @DisplayName("La fecha de envío no debe ser nula")
    void testFechaEnvioNoNula() {
        assertNotNull(deck.getFechaEnvio());
    }
}
