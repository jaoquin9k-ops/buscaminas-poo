package buscaminas.modelo;

public class CasillaSegura extends Casilla {

    private static final long serialVersionUID = 1L;

    private int minasAdyacentes;

    public CasillaSegura(int fila, int columna) {
        super(fila, columna);
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    @Override
    public boolean esMina() {
        return false;
    }

    @Override
    public boolean esVacia() {
        return minasAdyacentes == 0;
    }

    @Override
    protected String simboloDescubierta() {
        return esVacia() ? "V" : String.valueOf(minasAdyacentes);
    }
}
