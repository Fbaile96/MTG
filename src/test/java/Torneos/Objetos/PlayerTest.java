package Torneos.Objetos;

import org.junit.jupiter.api.*;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Player}.
 * Verifica la correcta creación, atributos y lógica de negocio del jugador.
 */
class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player(1, "Carlos García", "carlos@email.com", "CarlosG",
                100, new Date(), true, "pass123", false);
    }

    // ──────────────── CONSTRUCTORES ────────────────

    @Test
    @DisplayName("Constructor con ID asigna todos los campos correctamente")
    void testConstructorConId() {
        assertEquals(1, player.getId());
        assertEquals("Carlos García", player.getNombre());
        assertEquals("carlos@email.com", player.getEmail());
        assertEquals("CarlosG", player.getNickname());
        assertEquals(100, player.getPuntosRanking());
        assertTrue(player.isActivo());
        assertEquals("pass123", player.getPassword());
        assertFalse(player.isAdministrador());
    }

    @Test
    @DisplayName("Constructor sin ID no asigna ID")
    void testConstructorSinId() {
        Player p = new Player("Ana López", "ana@email.com", "AnaL",
                50, new Date(), true, "abc123", false);
        assertEquals(0, p.getId()); // ID por defecto
        assertEquals("Ana López", p.getNombre());
    }

    @Test
    @DisplayName("Constructor vacío crea objeto con valores por defecto")
    void testConstructorVacio() {
        Player p = new Player();
        assertEquals(0, p.getId());
        assertNull(p.getNombre());
        assertNull(p.getNickname());
    }

    // ──────────────── SETTERS / GETTERS ────────────────

    @Test
    @DisplayName("setNombre actualiza el nombre correctamente")
    void testSetNombre() {
        player.setNombre("Nuevo Nombre");
        assertEquals("Nuevo Nombre", player.getNombre());
    }

    @Test
    @DisplayName("setEmail actualiza el email correctamente")
    void testSetEmail() {
        player.setEmail("nuevo@email.com");
        assertEquals("nuevo@email.com", player.getEmail());
    }

    @Test
    @DisplayName("setPuntosRanking actualiza los puntos correctamente")
    void testSetPuntosRanking() {
        player.setPuntosRanking(500);
        assertEquals(500, player.getPuntosRanking());
    }

    @Test
    @DisplayName("setActivo cambia el estado de la cuenta")
    void testSetActivo() {
        player.setActivo(false);
        assertFalse(player.isActivo());
    }

    @Test
    @DisplayName("setAdministrador otorga privilegios de admin")
    void testSetAdministrador() {
        player.setAdministrador(true);
        assertTrue(player.isAdministrador());
    }

    // ──────────────── VERIFICAR PASSWORD ────────────────

    @Test
    @DisplayName("verificarPassword devuelve true con contraseña correcta")
    void testVerificarPasswordCorrecta() {
        assertTrue(player.verificarPassword("pass123"));
    }

    @Test
    @DisplayName("verificarPassword devuelve false con contraseña incorrecta")
    void testVerificarPasswordIncorrecta() {
        assertFalse(player.verificarPassword("wrongpass"));
    }

    @Test
    @DisplayName("verificarPassword es sensible a mayúsculas")
    void testVerificarPasswordCaseSensitive() {
        assertFalse(player.verificarPassword("PASS123"));
    }

    @Test
    @DisplayName("verificarPassword devuelve false con cadena vacía")
    void testVerificarPasswordVacia() {
        assertFalse(player.verificarPassword(""));
    }

    // ──────────────── VALIDACIONES DE NEGOCIO ────────────────

    @Test
    @DisplayName("El nickname no debe ser nulo")
    void testNicknameNoNulo() {
        assertNotNull(player.getNickname());
    }

    @Test
    @DisplayName("Los puntos de ranking no deben ser negativos")
    void testPuntosRankingNoNegativos() {
        assertTrue(player.getPuntosRanking() >= 0);
    }
}
