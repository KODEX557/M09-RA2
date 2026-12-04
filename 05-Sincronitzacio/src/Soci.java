import java.util.Random;

public class Soci extends Thread {

    private final Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random random = new Random();
    private final int maxAnys = 10;

    public Soci(String nom) {
        super(nom);
        this.compte = Compte.getInstance();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        try {
            for (int mes = 0; mes < maxAnys * 12; mes++) {
                synchronized (compte) {
                    if (mes % 2 == 0) {
                        compte.setSaldo(compte.getSaldo() + aportacio);
                    } else {
                        compte.setSaldo(compte.getSaldo() - aportacio);
                    }
                }

                Thread.sleep(random.nextInt(esperaMax + 1));
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interromput");
        }
    }
}