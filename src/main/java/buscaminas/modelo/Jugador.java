package buscaminas.modelo;

import java.io.Serializable;

public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private int jugadas;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public int getJugadas() {
        return jugadas;
    }

    public void registrarJugada() {
        jugadas++;
    }
}
