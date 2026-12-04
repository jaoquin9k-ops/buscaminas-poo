package buscaminas.excepciones;
public class JuegoException extends Exception {

    private static final long serialVersionUID = 1L;

    public JuegoException(String mensaje) {
        super(mensaje);
    }

    protected static String etiqueta(int fila, int columna) {
        return "" + (char) ('A' + columna) + (fila + 1);
    }
}
