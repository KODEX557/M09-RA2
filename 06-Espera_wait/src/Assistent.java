import java.util.Random;

public class Assistent extends Thread {

    private static final float PROBABILITAT_RESERVA = 0.5f;
    private static final int ESPERA_MAX = 1000; 

    private final Esdeveniment esdeveniment;
    private final Random random = new Random();

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (random.nextFloat() < PROBABILITAT_RESERVA) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                Thread.sleep(random.nextInt(ESPERA_MAX + 1));
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interromput");
        }
    }
}