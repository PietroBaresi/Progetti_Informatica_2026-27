import java.util.ArrayList;

public class Sistema {
    private ArrayList<Lampadina> l;

    public Sistema() {
        l = new ArrayList<Lampadina>();
    }

    public void aggiungiLampadina(Lampadina a) {
        l.add(a);
    }

    public void rimuoviLampadina(Lampadina a) {
        a.cancellaDisegno();
        l.remove(a);
    }

    public void accendiTutte() {
        for (int i = 0; i < l.size(); i++) {
            l.get(i).accendi();
        }
    }

    public void spegniTutte() {
        for (int i = 0; i < l.size(); i++) {
            l.get(i).spegni();
        }
    }

    public void aumentaLuminosita() {
        for (int i = 0; i < l.size(); i++) {
            l.get(i).aumentaLuminosita();
        }
    }

    public void diminuisciLuminosita() {
        for (int i = 0; i < l.size(); i++) {
            l.get(i).diminuisciLuminosita();
        }
    }

    public void cambiaColoreTutte(String colore) {
        for (int i = 0; i < l.size(); i++) {
            l.get(i).setColore(colore);
        }
    }

    public Lampadina getLampadina(int indice) {
        if (indice >= 0 && indice < l.size()) {
            return l.get(indice);
        }
        return null;
    }

    @Override
    public String toString() {
        String ris = "";
        for (int i = 0; i < l.size(); i++) {
            ris += (i + 1) + ": " + l.get(i).getNome() + "\n";
        }
        return ris;
    }
}
