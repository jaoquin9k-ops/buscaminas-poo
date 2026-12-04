package buscaminas.persistencia;

import buscaminas.modelo.Juego;
import java.io.IOException;

public interface RepositorioPartida {

    void guardar(Juego juego) throws IOException;
    Juego cargar() throws IOException, ClassNotFoundException;
    boolean existe();
}
