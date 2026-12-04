package buscaminas.persistencia;

import static org.junit.jupiter.api.Assertions.*;

import buscaminas.modelo.EstadoJuego;
import buscaminas.modelo.Jugador;
import buscaminas.modelo.Juego;
import buscaminas.modelo.Tablero;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class RepositorioArchivoTest {

    @TempDir
    Path carpeta;

    @Test
    void guardarYCargarConservaElEstadoDeLaPartida() throws Exception {
        Juego original = new Juego(new Jugador("Luis"),
                new Tablero(3, Collections.singletonList(new int[]{0, 0})));
        original.descubrir(1, 1);
        original.alternarMarca(2, 2);

        RepositorioArchivo repositorio = new RepositorioArchivo(carpeta.resolve("partida.dat"));
        repositorio.guardar(original);
        Juego cargado = repositorio.cargar();

        assertEquals("Luis", cargado.getJugador().getNombre());
        assertEquals(1, cargado.getJugador().getJugadas());
        assertEquals(EstadoJuego.EN_CURSO, cargado.getEstado());
        assertEquals("1", cargado.getTablero().representarCasilla(1, 1, false));
        assertEquals("F", cargado.getTablero().representarCasilla(2, 2, false));
    }

    @Test
    void existeEsFalsoSinArchivoYCargarFalla() {
        RepositorioArchivo repositorio = new RepositorioArchivo(carpeta.resolve("no-existe.dat"));
        assertFalse(repositorio.existe());
        assertThrows(IOException.class, repositorio::cargar);
    }
}
