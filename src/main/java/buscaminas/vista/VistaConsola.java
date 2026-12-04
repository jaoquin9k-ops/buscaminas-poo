package buscaminas.vista;

import buscaminas.modelo.Tablero;
import java.util.Scanner;

public class VistaConsola {

    private final Scanner entrada = new Scanner(System.in);

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("[!] " + mensaje);
    }

    public void mostrarMenu() {
        System.out.println();
        System.out.println("-BUSC4M1N4S-");
        System.out.println("1.Nueva partida");
        System.out.println("2.Continuar partida guardada");
        System.out.println("3.Salir");
    }

    public void mostrarAyuda() {
        System.out.println();
        System.out.println("Comandos:");
        System.out.println("  A5     descubrir la casilla A5 (columna A, fila 5)");
        System.out.println("  M A5   marcar o desmarcar la casilla A5 con F");
        System.out.println("  G      guardar la partida");
        System.out.println("  S      volver al menú, sin guardar");
        System.out.println("  ?      mostrar ayuda");
        System.out.println("Símbolos: # cubierta | F marcada | V vacía | 1-8 minas cerca | X mina");
    }

    public void mostrarTablero(Tablero tablero, boolean revelarTodo) {
        int tamanio = tablero.getTamanio();
        StringBuilder sb = new StringBuilder("\n    ");
        for (int c = 0; c < tamanio; c++) {
            sb.append((char) ('A' + c)).append(' ');
        }
        for (int f = 0; f < tamanio; f++) {
            sb.append(String.format("%n%2d  ", f + 1));
            for (int c = 0; c < tamanio; c++) {
                sb.append(tablero.representarCasilla(f, c, revelarTodo)).append(' ');
            }
        }
        System.out.println(sb);
    }

    public String pedirTexto(String indicacion) {
        System.out.print(indicacion);
        return entrada.nextLine();
    }

    public int pedirOpcion(String indicacion) {
        System.out.print(indicacion);
        try {
            return entrada.nextInt();
        } finally {
            entrada.nextLine(); 
        }
    }
}
