package buscaminas.excepciones;

public class CasillaYaDescubiertaException extends JuegoException {

    private static final long serialVersionUID = 1L;

    public CasillaYaDescubiertaException(int fila, int columna) {
        super("La casilla " + etiqueta(fila, columna) + " ya se descubrió");
    }
}
