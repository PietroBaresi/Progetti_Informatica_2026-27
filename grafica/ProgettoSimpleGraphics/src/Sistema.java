import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Sistema {
    private ArrayList<Lampadina> l;
    private ArrayList<String> nomiDisponibili;
    private ArrayList<Integer> xDisponibili;
    private ArrayList<Integer> yDisponibili;

    public Sistema() throws IOException {
        l = new ArrayList<>();
        nomiDisponibili = new ArrayList<>();
        xDisponibili = new ArrayList<>();
        yDisponibili = new ArrayList<>();
        caricaPosizioni("posizioni.txt");
    }

    private void caricaPosizioni(String nomeFile) throws IOException {
        FileReader fr = new FileReader(nomeFile);
        BufferedReader br = new BufferedReader(fr);

        String nome;
        while ((nome = br.readLine()) != null) {
            String rigaX = br.readLine();
            String rigaY = br.readLine();

            if (rigaX != null && rigaY != null) {
                nomiDisponibili.add(nome);
                xDisponibili.add(Integer.parseInt(rigaX));
                yDisponibili.add(Integer.parseInt(rigaY));
            }
        }

        br.close();
        fr.close();
    }

    public String getElencoPosizioni() {
        if (nomiDisponibili.isEmpty()) {
            return "Nessuna posizione disponibile.";
        }
        String ris = "--- POSIZIONI DISPONIBILI ---\n";
        for (int i = 0; i < nomiDisponibili.size(); i++) {
            ris += (i + 1) + ". " + nomiDisponibili.get(i) + "\n";
        }
        return ris;
    }

    public boolean aggiungiLampadina(int indicePosizione, int potenza) {
        if (indicePosizione < 0 || indicePosizione >= nomiDisponibili.size()) {
            return false;
        }
        String nome = nomiDisponibili.remove(indicePosizione);
        int x = xDisponibili.remove(indicePosizione);
        int y = yDisponibili.remove(indicePosizione);

        Lampadina nuova = new Lampadina(potenza, x, y);
        nuova.setPotenza(potenza);
        nuova.setNome(nome);
        nuova.accendi();
        l.add(nuova);
        return true;
    }

    public void aggiungiLampadina(Lampadina a) {
        l.add(a);
    }

    public void rimuoviLampadina(Lampadina a) {
        nomiDisponibili.add(a.getNome());
        xDisponibili.add(a.getX());
        yDisponibili.add(a.getY());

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
