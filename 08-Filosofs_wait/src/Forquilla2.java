public class Forquilla2 {

    public static final int LLIURE = -1;

    private final int numero;
    private int propietari;

    public Forquilla2(int numero) {
        this.numero = numero;
        this.propietari = LLIURE;
    }

    public int getNumero() {
        return numero;
    }

    public int getPropietari() {
        return propietari;
    }

    public void setPropietari(int propietari) {
        this.propietari = propietari;
    }
}