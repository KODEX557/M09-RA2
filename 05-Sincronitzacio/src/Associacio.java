public class Associacio {

    private static final int numSocis = 1000;
    private final Soci[] socis = new Soci[numSocis];

    public Associacio() {
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci("Soci-" + i);
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci s : socis) {
            s.start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for (Soci s : socis) {
            s.join();
        }
    }

    public void mostraBalancComptes() {
        System.out.printf("Saldo: %.2f%n", socis[0].getCompte().getSaldo());
    }

    public static void main(String[] args) throws InterruptedException {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperaPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}