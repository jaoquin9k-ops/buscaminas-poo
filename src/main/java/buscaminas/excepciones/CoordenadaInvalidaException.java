package buscaminas.excepciones;

public class CoordenadaInvalidaException extends JuegoException {

    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
