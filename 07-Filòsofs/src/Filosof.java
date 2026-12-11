import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private final Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    private void dorm(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + random.nextInt(maxMs - minMs + 1));
    }

    private void log(String missatge) {
        System.out.println("Filòsof: " + getName() + " " + missatge);
    }

    private void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                log("agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    log("agafa la forquilla dreta " + forquillaDreta.getNumero());

                    log("menja");
                    dorm(1000, 2000);

                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    log("ha acabat de menjar");

                    gana = 0;
                    haMenjat = true;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    log("deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    log("gana=" + gana);
                    dorm(500, 1000);
                }
            } else {
                gana++;
                log("gana=" + gana);
                dorm(500, 1000);
            }
        }
    }

    private void pensar() throws InterruptedException {
        log("pensant");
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