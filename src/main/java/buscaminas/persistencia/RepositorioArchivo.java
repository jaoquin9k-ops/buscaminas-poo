package buscaminas.persistencia;

import buscaminas.modelo.Juego;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class RepositorioArchivo implements RepositorioPartida {

    private final Path ruta;

    public RepositorioArchivo(Path ruta) {
        this.ruta = ruta;
    }

    @Override
    public void guardar(Juego juego) throws IOException {
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(ruta))) {
            salida.writeObject(juego);
        }
    }

    @Override
    public Juego cargar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(ruta))) {
            return (Juego) entrada.readObject();
        }
    }

    @Override
    public boolean existe() {
        return Files.exists(ruta);
    }
}
