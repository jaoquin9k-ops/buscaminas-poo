package buscaminas.controlador;

import static org.junit.jupiter.api.Assertions.*;

import buscaminas.excepciones.CoordenadaInvalidaException;
import org.junit.jupiter.api.Test;

class CoordenadaTest {

    @Test
    void B3EsColumnaUnoFilaDos() throws Exception {
        Coordenada c = Coordenada.parsear("B3");
        assertEquals(2, c.getFila());
        assertEquals(1, c.getColumna());
    }

    @Test
    void aceptaMinusculasYFilaDiez() throws Exception {
        Coordenada c = Coordenada.parsear("j10");
        assertEquals(9, c.getFila());
        assertEquals(9, c.getColumna());
    }

    @Test
    void rechazaTextoSinFormatoValido() {
        assertThrows(CoordenadaInvalidaException.class, () -> Coordenada.parsear("55"));
        assertThrows(CoordenadaInvalidaException.class, () -> Coordenada.parsear("AA"));
        assertThrows(CoordenadaInvalidaException.class, () -> Coordenada.parsear(""));
        assertThrows(CoordenadaInvalidaException.class, () -> Coordenada.parsear(null));
    }
}
