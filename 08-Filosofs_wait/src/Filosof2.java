import java.util.Random;

public class Filosof2 extends Thread {

    private final int numComensal;
    private Forquilla2 forquillaEsquerra;
    private Forquilla2 forquillaDreta;
    private int gana;
    private final Random random = new Random();

    public Filosof2(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
    }

    public Forquilla2 getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla2 forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla2 getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla2 forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    private void dorm(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + random.nextInt(maxMs - minMs + 1));
    }

    private void log(String missatge) {
        System.out.println(getName() + " " + missatge);
    }

    private void agafarForquillaEsquerra() throws InterruptedException {
        log("intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla2.LLIURE) {
                log("espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    private boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla2.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    private void alliberar(Forquilla2 forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla2.LLIURE);
            forquilla.notifyAll();
        }
    }

    private void agafarForquilles() throws InterruptedException {
        boolean teLesDues = false;

        while (!teLesDues) {
            agafarForquillaEsquerra();

            if (agafarForquillaDreta()) {
                teLesDues = true;
                log("té forquilles esq(" + forquillaEsquerra.getNumero()
                        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                log("deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                alliberar(forquillaEsquerra);
                gana++;
                dorm(500, 1000);
            }
        }
    }

    private void dixarForquilles() {
        alliberar(forquillaEsquerra);
        alliberar(forquillaDreta);
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        log("menja");
        dorm(1000, 2000);
        dixarForquilles();
        gana = 0;
        log("ha acabat de menjar");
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