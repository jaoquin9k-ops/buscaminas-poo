package buscaminas;

import buscaminas.controlador.ControladorJuego;
import buscaminas.persistencia.RepositorioArchivo;
import buscaminas.vista.VistaConsola;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {
        new ControladorJuego(new VistaConsola(), new RepositorioArchivo(Paths.get("partida.dat")))
                .iniciar();
    }
}
