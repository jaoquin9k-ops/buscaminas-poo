package buscaminas.controlador;

import buscaminas.excepciones.CoordenadaInvalidaException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Coordenada {

    private static final Pattern PATRON = Pattern.compile("^([A-Za-z])(\\d{1,2})$");

    private final int fila;
    private final int columna;

    private Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public static Coordenada parsear(String texto) throws CoordenadaInvalidaException {
        Matcher m = PATRON.matcher(texto == null ? "" : texto.trim());
        if (!m.matches()) {
            throw new CoordenadaInvalidaException(
                    "Coordenada inválida '" + texto + "'. Use letra y número, por ejemplo A5.");
        }
        int columna = Character.toUpperCase(m.group(1).charAt(0)) - 'A';
        int fila = Integer.parseInt(m.group(2)) - 1;
        return new Coordenada(fila, columna);
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }
}
