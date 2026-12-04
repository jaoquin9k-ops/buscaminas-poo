package buscaminas.controlador;

import buscaminas.excepciones.CoordenadaInvalidaException;
import buscaminas.excepciones.JuegoException;
import buscaminas.modelo.EstadoJuego;
import buscaminas.modelo.Jugador;
import buscaminas.modelo.Juego;
import buscaminas.modelo.Tablero;
import buscaminas.persistencia.RepositorioPartida;
import buscaminas.vista.VistaConsola;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

/** Controlador del patrón MVC: interpreta la entrada y coordina modelo y vista. */
public class ControladorJuego {

    private final VistaConsola vista;
    private final RepositorioPartida repositorio;
    private Juego juego;

    public ControladorJuego(VistaConsola vista, RepositorioPartida repositorio) {
        this.vista = vista;
        this.repositorio = repositorio;
    }

    public void iniciar() {
        boolean salir = false;
        try {
            while (!salir) {
                vista.mostrarMenu();
                try {
                    salir = ejecutarOpcion(vista.pedirOpcion("Opción: "));
                } catch (InputMismatchException e) {
                    vista.mostrarError("Debe ingresar un número del menú.");
                }
            }
        } catch (NoSuchElementException e) {
        }
        vista.mostrarMensaje("¡Hasta pronto!");
    }

    private boolean ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                nuevaPartida();
                return false;
            case 2:
                continuarPartida();
                return false;
            case 3:
                return true;
            default:
                vista.mostrarError("Opción inexistente: " + opcion);
                return false;
        }
    }

    private void nuevaPartida() {
        String nombre = vista.pedirTexto("Nombre del jugador: ").trim();
        if (nombre.isEmpty()) {
            nombre = "Jugador";
        }
        juego = new Juego(new Jugador(nombre), new Tablero());
        jugar();
    }

    private void continuarPartida() {
        if (!repositorio.existe()) {
            vista.mostrarError("No hay una partida guardada.");
            return;
        }
        try {
            juego = repositorio.cargar();
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarError("No se pudo cargar la partida: " + e.getMessage());
            return;
        }
        vista.mostrarMensaje("Partida de " + juego.getJugador().getNombre() + " cargada.");
        jugar();
    }

    private void jugar() {
        vista.mostrarAyuda();
        boolean volverAlMenu = false;
        while (!volverAlMenu && !juego.estaTerminado()) {
            vista.mostrarTablero(juego.getTablero(), false);
            volverAlMenu = procesarComando(vista.pedirTexto("> "));
        }
        if (juego.estaTerminado()) {
            mostrarResultado();
        }
    }

    private boolean procesarComando(String linea) {
        String[] partes = linea.trim().toUpperCase().split("\\s+");
        try {
            switch (partes[0]) {
                case "S":
                    return true;
                case "G":
                    guardar();
                    return false;
                case "?":
                    vista.mostrarAyuda();
                    return false;
                case "M":
                    marcar(partes);
                    return false;
                default:
                    descubrir(partes[0]);
                    return false;
            }
        } catch (JuegoException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }

    private void descubrir(String texto) throws JuegoException {
        Coordenada coordenada = Coordenada.parsear(texto);
        juego.descubrir(coordenada.getFila(), coordenada.getColumna());
    }

    private void marcar(String[] partes) throws JuegoException {
        if (partes.length < 2) {
            throw new CoordenadaInvalidaException("Use: M <coordenada>, por ejemplo M B3.");
        }
        Coordenada coordenada = Coordenada.parsear(partes[1]);
        juego.alternarMarca(coordenada.getFila(), coordenada.getColumna());
    }

    private void guardar() {
        try {
            repositorio.guardar(juego);
            vista.mostrarMensaje("Partida guardada.");
        } catch (IOException e) {
            vista.mostrarError("No se pudo guardar la partida: " + e.getMessage());
        }
    }

    private void mostrarResultado() {
        vista.mostrarTablero(juego.getTablero(), true);
        Jugador jugador = juego.getJugador();
        if (juego.getEstado() == EstadoJuego.VICTORIA) {
            vista.mostrarMensaje("¡Victoria, " + jugador.getNombre() + "! Jugadas: " + jugador.getJugadas());
        } else {
            vista.mostrarMensaje("¡BOOM! Descubriste una mina. Derrota, " + jugador.getNombre() + ".");
        }
    }
}
