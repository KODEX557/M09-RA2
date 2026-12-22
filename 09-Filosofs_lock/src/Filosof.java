import java.util.Random;

public class Filosof extends Thread {

    private long iniciGana;
    private long fiGana;
    private long gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        resetGana();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    private void log(String missatge) {
        System.out.println(getName() + " " + missatge);
    }

    private void dorm(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + random.nextInt(maxMs - minMs + 1));
    }

    private void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    private void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    private void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        log("té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    private void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        log("deixa les forquilles");
    }

    private long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    private void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        try {
            log("menja amb gana " + calcularGana());
            dorm(1000, 2000);
            log("ha acabat de menjar");
            resetGana();
        } finally {
            dixarForquilles();
        }
    }

    private void pensar() throws InterruptedException {
        log("pensant");
        resetGana();
        dorm(1000, 2000);
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            log("interromput");
        }
    }
}