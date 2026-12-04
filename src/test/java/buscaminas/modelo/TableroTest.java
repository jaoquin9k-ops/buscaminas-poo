package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.*;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CoordenadaInvalidaException;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TableroTest {

    /** Tablero 3x3 con una sola mina en A1 (fila 0, columna 0). */
    private Tablero tableroConMinaEnEsquina() {
        return new Tablero(3, Collections.singletonList(new int[]{0, 0}));
    }

    @Test
    void tableroEstandarTieneDiezMinasEnUnaMatrizDe10x10() throws Exception {
        Tablero tablero = new Tablero(10, 10, new Random(42));
        int minas = 0;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (tablero.obtenerCasilla(f, c).esMina()) {
                    minas++;
                }
            }
        }
        assertEquals(10, tablero.getTamanio());
        assertEquals(10, minas);
    }

    @Test
    void casillaSeguraMuestraCuantasMinasTieneAlrededor() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        assertFalse(tablero.descubrir(1, 1));
        assertEquals("1", tablero.representarCasilla(1, 1, false));
    }

    @Test
    void descubrirUnaMinaDevuelveVerdadero() throws Exception {
        assertTrue(tableroConMinaEnEsquina().descubrir(0, 0));
    }

    @Test
    void descubrirCasillaVaciaExpandeHastaLosNumeros() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(2, 2);
        assertEquals("V", tablero.representarCasilla(2, 2, false));
        assertEquals("1", tablero.representarCasilla(0, 1, false));
        assertEquals("#", tablero.representarCasilla(0, 0, false)); // la mina sigue cubierta
        assertTrue(tablero.haGanado());
    }

    @Test
    void descubrirDosVecesLaMismaCasillaLanzaExcepcion() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(1, 1);
        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.descubrir(1, 1));
    }

    @Test
    void noSePuedeDescubrirUnaCasillaMarcada() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.alternarMarca(1, 1);
        assertEquals("F", tablero.representarCasilla(1, 1, false));
        assertThrows(CasillaMarcadaException.class, () -> tablero.descubrir(1, 1));
    }

    @Test
    void marcarDosVecesQuitaLaMarca() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.alternarMarca(1, 1);
        tablero.alternarMarca(1, 1);
        assertEquals("#", tablero.representarCasilla(1, 1, false));
    }

    @Test
    void coordenadaFueraDelTableroLanzaExcepcion() {
        Tablero tablero = tableroConMinaEnEsquina();
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.descubrir(3, 0));
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.descubrir(-1, 0));
    }

    @Test
    void noSeAceptanMasMinasQueCasillasSeguras() {
        assertThrows(IllegalArgumentException.class, () -> new Tablero(2, 4, new Random()));
    }

    @Test
    void laMinaSeMuestraComoXAlRevelarElTablero() {
        assertEquals("X", tableroConMinaEnEsquina().representarCasilla(0, 0, true));
    }
}
