import graphics.Color;
import graphics.Ellipse;
import graphics.Text;

public class Lampadina {
    final static int minD = 20;
    final static int maxD = 50;
    final static int elimina = -2000;
    private static int contatore = 0;

    private int potenza;
    private String colori;
    private boolean accese;
    private int intensita;
    private String nome;
    private int xIniziale;
    private int yIniziale;
    private Ellipse lampadina;
    private Text testoNome;

    public Lampadina(int potenza) {
        this.potenza = potenza;
        if (this.potenza < 1 || this.potenza > 100) {
            this.potenza = 10;
        }
        this.intensita = 100;
        this.colori = "giallo";
        this.accese = false;

        int x = 50 + (contatore * 80);
        contatore++;

        this.xIniziale = x;
        this.yIniziale = 50;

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

        contatore++;

        this.xIniziale = x;
        this.yIniziale = y;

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
        this.xIniziale = l.xIniziale;
        this.yIniziale = l.yIniziale;
        this.lampadina = new Ellipse(l.lampadina.getX(), l.lampadina.getY(), l.lampadina.getWidth(), l.lampadina.getHeight());
        this.lampadina.draw();
        setNome(l.nome);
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

    private void aggiornaPosizioneTesto() {
        if (testoNome != null) {
            int centroX = lampadina.getX() + (lampadina.getWidth() / 2);
            int x = centroX - (testoNome.getWidth() / 2);
            int y = lampadina.getY() + lampadina.getHeight() + 5;

            int dx = x - testoNome.getX();
            int dy = y - testoNome.getY();
            testoNome.translate(dx, dy);
        }
    }

    public void setNome(String nome) {
        this.nome = nome;
        if (testoNome != null) {
            testoNome.translate(elimina, elimina);
        }
        testoNome = new Text(lampadina.getX(), lampadina.getY(), nome);
        testoNome.draw();
        aggiornaPosizioneTesto();
    }

    public void setPotenza(int potenza) {
        this.potenza = potenza;
        if (potenza == 100 && lampadina.getWidth() == minD) {
            lampadina.grow(maxD - minD, maxD - minD);
        }else{
            double diametroTarget = minD + ((this.potenza / 100.0) * (maxD - minD));
            double delta = (diametroTarget - lampadina.getWidth()) / 2.0;
            lampadina.grow(delta, delta);
        }
        aggiornaPosizioneTesto();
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
        this.intensita += 20;
        if (this.intensita > 100) {
            this.intensita = 100;
        }
        aggiornaColoriAccese();
    }

    public void diminuisciLuminosita() {
        this.intensita -= 20;
        if (this.intensita < 0) {
            this.intensita = 0;
        }
        aggiornaColoriAccese();
    }

    public String getNome() {
        return this.nome;
    }

    public int getX() {
        return this.xIniziale;
    }

    public int getY() {
        return this.yIniziale;
    }

    public void cancellaDisegno() {
        lampadina.translate(elimina, elimina);
        if (testoNome != null) {
            testoNome.translate(elimina, elimina);
        }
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
