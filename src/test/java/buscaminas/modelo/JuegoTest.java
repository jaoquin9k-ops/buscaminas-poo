package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JuegoTest {

    private Juego juego;

    @BeforeEach
    void preparar() {
        Tablero tablero = new Tablero(3, Collections.singletonList(new int[]{0, 0}));
        juego = new Juego(new Jugador("Ana"), tablero);
    }

    @Test
    void laPartidaIniciaEnCurso() {
        assertEquals(EstadoJuego.EN_CURSO, juego.getEstado());
    }

    @Test
    void descubrirUnaMinaTerminaEnDerrota() throws Exception {
        juego.descubrir(0, 0);
        assertEquals(EstadoJuego.DERROTA, juego.getEstado());
        assertTrue(juego.estaTerminado());
    }

    @Test
    void descubrirTodasLasSegurasTerminaEnVictoria() throws Exception {
        juego.descubrir(2, 2);
        assertEquals(EstadoJuego.VICTORIA, juego.getEstado());
    }

    @Test
    void cadaJugadaValidaSeContabiliza() throws Exception {
        juego.descubrir(1, 1);
        assertEquals(1, juego.getJugador().getJugadas());
    }

    @Test
    void noSePuedeJugarDespuesDeTerminar() throws Exception {
        juego.descubrir(0, 0);
        assertThrows(IllegalStateException.class, () -> juego.descubrir(1, 1));
    }
}
