public class Taula2 {

    private final Filosof2[] comensals;
    private final Forquilla2[] forquilles;

    public Taula2(int numFilosofs) {
        comensals = new Filosof2[numFilosofs];
        forquilles = new Forquilla2[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla2(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof2(i);
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (Filosof2 f : comensals) {
            System.out.println("Comensal:" + f.getName()
                    + " esq:" + f.getForquillaEsquerra().getNumero()
                    + " dret:" + f.getForquillaDreta().getNumero());
        }
    }

    public void cridarATaula() {
        for (Filosof2 f : comensals) {
            f.start();
        }
    }

    public static void main(String[] args) {
        Taula2 taula = new Taula2(4);
        taula.showTaula();
        System.out.println("------------------------------");
        taula.cridarATaula();
    }
}