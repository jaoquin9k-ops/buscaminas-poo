package buscaminas.modelo;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import java.io.Serializable;




public abstract class Casilla implements Representable, Serializable {

    private static final long serialVersionUID = 1L;

    private static final String SIMBOLO_CUBIERTA = "#";
    private static final String SIMBOLO_MARCADA = "F";

    private final int fila;
    private final int columna;
    private boolean descubierta;
    private boolean marcada;

    protected Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public void alternarMarca() {
        marcada = !marcada;
    }

    public void descubrir() throws CasillaYaDescubiertaException, CasillaMarcadaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException(fila, columna);
        }
        if (marcada) {
            throw new CasillaMarcadaException(fila, columna);
        }
        descubierta = true;
    }

    /** Descubre la casilla sin validaciones (usado por la expansión automática). */
    public void revelar() {
        descubierta = true;
        marcada = false;
    }

    public abstract boolean esMina();

    public abstract boolean esVacia();

    protected abstract String simboloDescubierta();

    @Override
    public String representar() {
        if (descubierta) {
            return simboloDescubierta();
        }
        return marcada ? SIMBOLO_MARCADA : SIMBOLO_CUBIERTA;
    }

    
    @Override
    public String representarRevelada() {
        return simboloDescubierta();
    }
}
