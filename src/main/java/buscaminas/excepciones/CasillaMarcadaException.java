package buscaminas.excepciones;

public class CasillaMarcadaException extends JuegoException {

    private static final long serialVersionUID = 1L;

    public CasillaMarcadaException(int fila, int columna) {
        super("La casilla " + etiqueta(fila, columna)
                + " está marcada, quita la marca antes de descubrirla.");
    }
}
