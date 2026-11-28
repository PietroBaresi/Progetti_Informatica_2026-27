

import graphics.Color;
import graphics.Ellipse;
import graphics.Text;

import java.util.Arrays;

public class Lampadina {
    final static int MAX = 5;
    final static int minD = 20;
    final static int maxD = 50;

    private int potenza;
    private String[] colori = new String[MAX];
    private boolean[] accese = new boolean[MAX];
    private int intensita;
    private String nome;

    Ellipse[] lampadina = new Ellipse[MAX];

    public Lampadina(int potenza) {
        this.potenza = potenza;
        if (this.potenza < 1 || this.potenza > 100) {
            this.potenza = 10;
        }
        this.intensita = 100;
        this.nome = "";

        for (int i = 0; i < 5; i++) {
            this.colori[i] = "giallo";
            this.accese[i] = false;
            lampadina[i] = new Ellipse(50, 50 * i, minD, minD);
            lampadina[i].draw();

        }

    }

    public Lampadina(Lampadina l) {
        this.potenza = l.potenza;
        this.intensita = l.intensita;
        this.nome = l.nome;
        this.colori = l.colori.clone();
        this.accese = l.accese.clone();
    }

    private Color calcolaColoreConBianco(String nomeColore) {
        nomeColore = nomeColore.toLowerCase();
        Color coloreBase = Color.YELLOW;

        if (nomeColore.equals("rosso")) {
            coloreBase = Color.RED;
        } else if (nomeColore.equals("giallo")) {
            coloreBase = Color.YELLOW;
        } else if (nomeColore.equals("verde")) {
            coloreBase = Color.GREEN;
        } else if (nomeColore.equals("arancio")) {
            coloreBase = Color.ORANGE;
        } else if (nomeColore.equals("rosa")) {
            coloreBase = Color.PINK;
        } else if (nomeColore.equals("blu")) {
            coloreBase = Color.BLUE;
        }

        double fattoreBianco = (100 - this.intensita) / 100.0;
        int r = (int) Math.round(coloreBase.getRed() + (255 - coloreBase.getRed()) * fattoreBianco);
        int g = (int) Math.round(coloreBase.getGreen() + (255 - coloreBase.getGreen()) * fattoreBianco);
        int b = (int) Math.round(coloreBase.getBlue() + (255 - coloreBase.getBlue()) * fattoreBianco);

        return new Color(r, g, b);
    }

    public void setColore(String colore, int n) {
        if (n > 0 && n < 6) {
            this.colori[n - 1] = colore.toLowerCase();

            if (this.accese[n - 1]) {
                lampadina[n - 1].setColor(calcolaColoreConBianco(this.colori[n - 1]));
                lampadina[n - 1].fill();
            }
        }
    }

    public void setColore(String colore) {
        for (int i = 1; i <= 5; i++) {
            setColore(colore, i);
        }
    }

    public void accendiTutte() {
        for (int i = 0; i < 5; i++) {
            this.accese[i] = true;
            lampadina[i].setColor(calcolaColoreConBianco(this.colori[i]));
            lampadina[i].fill();
        }
    }

    public void spegniTutte() {
        for (int i = 0; i < 5; i++) {
            this.accese[i] = false;
            lampadina[i].setColor(Color.BLACK);
            lampadina[i].fill();
        }
    }

    public void accendi(int n) {
        if (n > 0 && n < 6) {
            this.accese[n - 1] = true;
            lampadina[n - 1].setColor(calcolaColoreConBianco(this.colori[n - 1]));
            lampadina[n - 1].fill();
        }
    }

    public void spegni(int n) {
        if (n > 0 && n < 6) {
            this.accese[n - 1] = false;
            lampadina[n - 1].setColor(Color.BLACK);
            lampadina[n - 1].fill();
        }
    }

    public void setNome(String nome, int n) {
        if (n > 0 && n < 6) {
            this.nome = nome;
            Text t = new Text(lampadina[n - 1].getX(), lampadina[n - 1].getY() + 40, nome);
            t.draw();
        }
    }

    public void setPotenza(int potenza, int n) {
        this.potenza = potenza;
        if (potenza == 100) {
            lampadina[n - 1].grow(maxD - minD, maxD - minD);
        }
        }

    public void aumentaLuminosita() {
        this.intensita += 10;

        if (this.intensita > 100) {
            this.intensita = 100;
        }

        aggiornaColoriAccese();
    }

    public void diminuisciLuminosita() {
        this.intensita -= 10;

        if (this.intensita < 0) {
            this.intensita = 0;
        }

        aggiornaColoriAccese();
    }

    private void aggiornaColoriAccese() {
        for (int i = 0; i < 5; i++) {
            if (this.accese[i]) {
                lampadina[i].setColor(calcolaColoreConBianco(this.colori[i]));
                lampadina[i].fill();
            }
        }
    }

    @Override

    public String toString() {
        String s = "potenza = " + potenza + ", colori = ";
        for (int i = 0; i < MAX; i++) {
            s += colori[i] + ", ";
        }
        s += ", intensita = " + intensita + ", accese = ";
        for (int i = 0; i < MAX; i++) {
            s += accese[i] + ", ";
        }
        s += ", nome = " + nome + '\'';

        return s;
    }

}

 