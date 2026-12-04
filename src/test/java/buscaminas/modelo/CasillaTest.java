package buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.*;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import org.junit.jupiter.api.Test;

class CasillaTest {

    @Test
    void unaCasillaNuevaEstaCubierta() {
        Casilla casilla = new CasillaSegura(0, 0);
        assertFalse(casilla.estaDescubierta());
        assertEquals("#", casilla.representar());
    }

    @Test
    void laMinaSeRepresentaConX() throws Exception {
        Casilla mina = new CasillaMina(0, 0);
        mina.descubrir();
        assertTrue(mina.esMina());
        assertEquals("X", mina.representar());
    }

    @Test
    void casillaSeguraSinMinasCercaSeRepresentaConV() throws Exception {
        Casilla vacia = new CasillaSegura(0, 0);
        vacia.descubrir();
        assertTrue(vacia.esVacia());
        assertEquals("V", vacia.representar());
    }

    @Test
    void casillaSeguraConMinasCercaMuestraElNumero() throws Exception {
        CasillaSegura casilla = new CasillaSegura(0, 0);
        casilla.setMinasAdyacentes(3);
        casilla.descubrir();
        assertEquals("3", casilla.representar());
    }

    @Test
    void descubrirDosVecesLanzaExcepcionPersonalizada() throws Exception {
        Casilla casilla = new CasillaSegura(0, 0);
        casilla.descubrir();
        assertThrows(CasillaYaDescubiertaException.class, casilla::descubrir);
    }

    @Test
    void unaCasillaMarcadaNoSePuedeDescubrir() {
        Casilla casilla = new CasillaSegura(0, 0);
        casilla.alternarMarca();
        assertThrows(CasillaMarcadaException.class, casilla::descubrir);
    }
}
