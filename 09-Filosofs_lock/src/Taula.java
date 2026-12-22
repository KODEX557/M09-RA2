public class Taula {

    private final Filosof[] comensals;
    private final Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        // La forquilla dreta d'un filòsof és l'esquerra del de la dreta
        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof("Fil" + i);
            comensals[i].setForquillaEsquerra(forquilles[i]);
            comensals[i].setForquillaDreta(forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println("Comensal:" + f.getName()
                    + " esq:" + f.getForquillaEsquerra().getNum()
                    + " dret:" + f.getForquillaDreta().getNum());
        }
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        System.out.println("-----------------------------");
        taula.cridarATaula();
    }
}