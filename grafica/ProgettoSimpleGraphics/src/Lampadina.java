import graphics.Color;
import graphics.Ellipse;
import graphics.Text;

public class Lampadina {
    final static int MAX = 5;
    final static int minD = 20;
    final static int maxD = 50;
    private static int contatore = 0;

    private int potenza;
    private String colori;
    private boolean accese;
    private int intensita;
    private String nome;
    Ellipse lampadina;
    Text testoNome;

    public Lampadina(int potenza) {
        this.potenza = potenza;
        if (this.potenza < 1 || this.potenza > 100) {
            this.potenza = 10;
        }
        this.intensita = 100;
        this.colori = "giallo";
        this.accese = false;

        int x = 50 + (contatore * 80);
        contatore++; // parte da 1

        lampadina = new Ellipse(x, 50, minD, minD);
        lampadina.draw();
        setNome("" + contatore);
    }

    public Lampadina(int potenza, int x, int y) {
        this.potenza = potenza;
        if (this.potenza < 1 || this.potenza > 100) {
            this.potenza = 10;
        }
        this.intensita = 100;
        this.colori = "giallo";
        this.accese = false;

        contatore++; // parte da 1

        lampadina = new Ellipse(x, y, minD, minD);
        lampadina.draw();
        setNome("" + contatore);
    }

    public Lampadina(Lampadina l) {
        this.potenza = l.potenza;
        this.intensita = l.intensita;
        this.nome = l.nome;
        this.colori = l.colori;
        this.accese = l.accese;

        int x = 50 + (contatore * 80);
        contatore++;
        lampadina = new Ellipse(x, 50, minD, minD);
        lampadina.draw();
        setNome(this.nome);
        if (this.accese) {
            aggiornaColoriAccese();
        }
    }

    private Color calcolaColore(String nomeColore) {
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

    public void setColore(String colore) {
        this.colori = colore;
        aggiornaColoriAccese();
    }

    public void accendi() {
        this.accese = true;
        lampadina.setColor(calcolaColore(this.colori));
        lampadina.fill();
    }

    public void spegni() {
        this.accese = false;
        lampadina.setColor(Color.BLACK);
        lampadina.fill();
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

    public void setNome(String nome) {
        this.nome = nome;
        testoNome = new Text(lampadina.getX(), lampadina.getY() + 25, nome);
        testoNome.draw();
    }

    public String getNome() {
        return this.nome;
    }

    public void setPotenza(int potenza) {
        this.potenza = potenza;
        if (potenza == 100) {
            lampadina.grow(maxD - minD, maxD - minD);
        }
    }

    public void cancellaDisegno() {
        lampadina.setColor(Color.WHITE);
    }

    private void aggiornaColoriAccese() {
        if (this.accese) {
            lampadina.setColor(calcolaColore(this.colori));
            lampadina.fill();
        }
    }

    @Override
    public String toString() {
        return "potenza = " + potenza + ", colore = " + colori + ", intensita = " + intensita + ", accese = " + accese + ", nome = " + nome;
    }
}
