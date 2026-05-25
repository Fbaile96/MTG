package Torneos.Objetos;

import org.junit.jupiter.api.*;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Tournament}.
 * Verifica la correcta creación y atributos de un torneo.
 */
class TournamentTest {

    private Tournament tournament;
    private Date fechaInicio;
    private Date fechaFin;

    @BeforeEach
    void setUp() {
        fechaInicio = new Date(2025 - 1900, 5, 1);  // 01/06/2025
        fechaFin    = new Date(2025 - 1900, 5, 2);  // 02/06/2025
        tournament  = new Tournament(1, "Grand Prix Zaragoza", "Standard",
                fechaInicio, fechaFin, 500.0, 32, false, 1);
    }

    // ──────────────── CONSTRUCTORES ────────────────

    @Test
    @DisplayName("Constructor completo asigna todos los campos")
    void testConstructorCompleto() {
        assertEquals(1, tournament.getId());
        assertEquals("Grand Prix Zaragoza", tournament.getNombre());
        assertEquals("Standard", tournament.getFormato());
        assertEquals(500.0f, tournament.getPremio(), 0.01f);
        assertEquals(32, tournament.getMaxJugadores());
        assertFalse(tournament.isInvitacion());
        assertEquals(1, tournament.getUbicacion_id());
    }

    @Test
    @DisplayName("Constructor sin ID asigna los campos principales")
    void testConstructorSinId() {
        Tournament t = new Tournament("Torneo Local", "Modern",
                fechaInicio, fechaFin, 100.0, 16, true);
        assertEquals("Torneo Local", t.getNombre());
        assertEquals("Modern", t.getFormato());
        assertTrue(t.isInvitacion());
        assertEquals(16, t.getMaxJugadores());
    }

    @Test
    @DisplayName("Constructor vacío crea objeto con valores por defecto")
    void testConstructorVacio() {
        Tournament t = new Tournament();
        assertEquals(0, t.getId());
        assertNull(t.getNombre());
    }

    // ──────────────── SETTERS / GETTERS ────────────────

    @Test
    @DisplayName("setNombre actualiza el nombre correctamente")
    void testSetNombre() {
        tournament.setNombre("Nuevo Torneo");
        assertEquals("Nuevo Torneo", tournament.getNombre());
    }

    @Test
    @DisplayName("setFormato actualiza el formato correctamente")
    void testSetFormato() {
        tournament.setFormato("Legacy");
        assertEquals("Legacy", tournament.getFormato());
    }

    @Test
    @DisplayName("setPremio actualiza el premio correctamente")
    void testSetPremio() {
        tournament.setPremio(1000.0f);
        assertEquals(1000.0f, tournament.getPremio(), 0.01f);
    }

    @Test
    @DisplayName("setMaxJugadores actualiza el máximo de jugadores")
    void testSetMaxJugadores() {
        tournament.setMaxJugadores(64);
        assertEquals(64, tournament.getMaxJugadores());
    }

    @Test
    @DisplayName("setInvitacion actualiza el flag de invitación")
    void testSetInvitacion() {
        tournament.setInvitacion(true);
        assertTrue(tournament.isInvitacion());
    }

    // ──────────────── VALIDACIONES DE NEGOCIO ────────────────

    @Test
    @DisplayName("El nombre del torneo no debe ser nulo")
    void testNombreNoNulo() {
        assertNotNull(tournament.getNombre());
    }

    @Test
    @DisplayName("El máximo de jugadores debe ser positivo")
    void testMaxJugadoresPositivo() {
        assertTrue(tournament.getMaxJugadores() > 0);
    }

    @Test
    @DisplayName("El premio no debe ser negativo")
    void testPremioNoNegativo() {
        assertTrue(tournament.getPremio() >= 0);
    }

    @Test
    @DisplayName("La fecha de inicio no debe ser nula")
    void testFechaInicioNoNula() {
        assertNotNull(tournament.getFechaInicio());
    }

    @Test
    @DisplayName("La fecha de fin no debe ser nula")
    void testFechaFinNoNula() {
        assertNotNull(tournament.getFechaFin());
    }
}
