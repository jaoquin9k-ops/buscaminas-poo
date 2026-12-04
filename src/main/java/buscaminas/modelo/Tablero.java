package buscaminas.modelo;

import buscaminas.excepciones.CasillaMarcadaException;
import buscaminas.excepciones.CasillaYaDescubiertaException;
import buscaminas.excepciones.CoordenadaInvalidaException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int TAMANIO_ESTANDAR = 10;
    public static final int MINAS_ESTANDAR = 10;

    private final int tamanio;
    private final int totalMinas;
    private final Casilla[][] casillas;
    private int segurasDescubiertas;

  
    public Tablero() {
        this(TAMANIO_ESTANDAR, MINAS_ESTANDAR, new Random());
    }

    public Tablero(int tamanio, int minas, Random azar) {
        this(tamanio, generarMinasAleatorias(tamanio, minas, azar));
    }
    public Tablero(int tamanio, List<int[]> posicionesMinas) {
        if (tamanio < 2) {
            throw new IllegalArgumentException("El tablero debe ser de al menos 2x2.");
        }
        this.tamanio = tamanio;
        this.casillas = new Casilla[tamanio][tamanio];
        this.totalMinas = construirCasillas(posicionesMinas);
        if (totalMinas >= tamanio * tamanio) {
            throw new IllegalArgumentException("Debe haber al menos una casilla segura.");
        }
        calcularMinasAdyacentes();
    }

    private static List<int[]> generarMinasAleatorias(int tamanio, int minas, Random azar) {
        if (minas < 1 || minas >= tamanio * tamanio) {
            throw new IllegalArgumentException("Cantidad de minas inválida: " + minas);
        }
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < tamanio * tamanio; i++) {
            indices.add(i);
        }
        Collections.shuffle(indices, azar);
        List<int[]> posiciones = new ArrayList<>();
        for (int i = 0; i < minas; i++) {
            int indice = indices.get(i);
            posiciones.add(new int[]{indice / tamanio, indice % tamanio});
        }
        return posiciones;
    }

    private int construirCasillas(List<int[]> posicionesMinas) {
        boolean[][] hayMina = new boolean[tamanio][tamanio];
        for (int[] posicion : posicionesMinas) {
            hayMina[posicion[0]][posicion[1]] = true;
        }
        int minas = 0;
        for (int f = 0; f < tamanio; f++) {
            for (int c = 0; c < tamanio; c++) {
                if (hayMina[f][c]) {
                    casillas[f][c] = new CasillaMina(f, c);
                    minas++;
                } else {
                    casillas[f][c] = new CasillaSegura(f, c);
                }
            }
        }
        return minas;
    }

    private void calcularMinasAdyacentes() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla instanceof CasillaSegura) {
                    int minas = 0;
                    for (Casilla vecina : vecinos(casilla.getFila(), casilla.getColumna())) {
                        if (vecina.esMina()) {
                            minas++;
                        }
                    }
                    ((CasillaSegura) casilla).setMinasAdyacentes(minas);
                }
            }
        }
    }

    private List<Casilla> vecinos(int fila, int columna) {
        List<Casilla> resultado = new ArrayList<>();
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int f = fila + df;
                int c = columna + dc;
                boolean esLaMisma = df == 0 && dc == 0;
                if (!esLaMisma && f >= 0 && f < tamanio && c >= 0 && c < tamanio) {
                    resultado.add(casillas[f][c]);
                }
            }
        }
        return resultado;
    }

    public Casilla obtenerCasilla(int fila, int columna) throws CoordenadaInvalidaException {
        try {
            return casillas[fila][columna];
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new CoordenadaInvalidaException("La coordenada está fuera del tablero.");
        }
    }

    public boolean descubrir(int fila, int columna) throws CoordenadaInvalidaException,
            CasillaYaDescubiertaException, CasillaMarcadaException {
        Casilla casilla = obtenerCasilla(fila, columna);
        casilla.descubrir();
        if (casilla.esMina()) {
            return true;
        }
        segurasDescubiertas++;
        if (casilla.esVacia()) {
            expandirDesde(casilla);
        }
        return false;
    }

    private void expandirDesde(Casilla origen) {
        Deque<Casilla> pendientes = new ArrayDeque<>();
        pendientes.push(origen);
        while (!pendientes.isEmpty()) {
            Casilla actual = pendientes.pop();
            for (Casilla vecina : vecinos(actual.getFila(), actual.getColumna())) {
                if (!vecina.estaDescubierta() && !vecina.esMina() && !vecina.estaMarcada()) {
                    vecina.revelar();
                    segurasDescubiertas++;
                    if (vecina.esVacia()) {
                        pendientes.push(vecina);
                    }
                }
            }
        }
    }

    public void alternarMarca(int fila, int columna)
            throws CoordenadaInvalidaException, CasillaYaDescubiertaException {
        Casilla casilla = obtenerCasilla(fila, columna);
        if (casilla.estaDescubierta()) {
            throw new CasillaYaDescubiertaException(fila, columna);
        }
        casilla.alternarMarca();
    }

    public boolean haGanado() {
        return segurasDescubiertas == tamanio * tamanio - totalMinas;
    }

    public String representarCasilla(int fila, int columna, boolean revelarTodo) {
        Casilla casilla = casillas[fila][columna];
        return revelarTodo ? casilla.representarRevelada() : casilla.representar();
    }

    public int getTamanio() {
        return tamanio;
    }

    public int getTotalMinas() {
        return totalMinas;
    }
}
