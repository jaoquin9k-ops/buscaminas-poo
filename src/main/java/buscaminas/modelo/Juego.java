package buscaminas.modelo;

import buscaminas.excepciones.JuegoException;
import java.io.Serializable;

public class Juego implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Jugador jugador;
    private final Tablero tablero;
    private EstadoJuego estado = EstadoJuego.EN_CURSO;

    public Juego(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;
    }

    public void descubrir(int fila, int columna) throws JuegoException {
        verificarEnCurso();
        boolean eraMina = tablero.descubrir(fila, columna);
        jugador.registrarJugada();
        if (eraMina) {
            estado = EstadoJuego.DERROTA;
        } else if (tablero.haGanado()) {
            estado = EstadoJuego.VICTORIA;
        }
    }

    public void alternarMarca(int fila, int columna) throws JuegoException {
        verificarEnCurso();
        tablero.alternarMarca(fila, columna);
    }

    private void verificarEnCurso() {
        if (estaTerminado()) {
            throw new IllegalStateException("La partida ya terminó.");
        }
    }

    public boolean estaTerminado() {
        return estado != EstadoJuego.EN_CURSO;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public EstadoJuego getEstado() {
        return estado;
    }
}
