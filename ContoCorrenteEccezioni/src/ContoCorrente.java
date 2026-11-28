public class ContoCorrente {
    private String cognome;
    private String nome;
    private String codice;
    private double saldo;
    private Operazioni[] op;
    final int MAX_OPERAZIONI = 1000;
    private int contatore = 0;

    public ContoCorrente(String cognome, String nome, String codice) {
        this.cognome = cognome;
        this.nome = nome;
        this.codice = codice;
        this.saldo = 0.0;
        this.op = new Operazioni[MAX_OPERAZIONI];
    }

    // Metodo preleva
    public double preleva(double soldi) throws OperazioniNonDisponibileException {
        if (soldi <= 0) {
            throw new OperazioniNonDisponibileException("L'importo da prelevare deve essere maggiore di zero.");
        }
        if (this.saldo - soldi < 0) {
            throw new OperazioniNonDisponibileException("Saldo insufficiente per completare il prelievo.");
        }
        this.saldo -= soldi;
        return this.saldo;
    }

    // Metodo deposita
    public double deposita(double soldi) throws OperazioniNonDisponibileException {
        if (soldi <= 0) {
            throw new OperazioniNonDisponibileException("L'importo da depositare deve essere maggiore di zero.");
        }
        this.saldo += soldi;
        return this.saldo;
    }

    // Metodo eseguiOperazioni
    public void eseguiOperazioni(Operazioni o) throws OperazioniNonDisponibileException {
        if (o == null) {
            throw new OperazioniNonDisponibileException("L'operazione passata è nulla.");
        }
        if (contatore >= MAX_OPERAZIONI) {
            throw new OperazioniNonDisponibileException("Raggiunto il limite massimo di operazioni consentite.");
        }

        if (o.isDeposito()) {
            deposita(o.getImporto());
        } else if (o.isPrelievo()) {
            preleva(o.getImporto());
        } else {
            throw new OperazioniNonDisponibileException("Tipo di operazione non riconosciuto.");
        }
        this.op[contatore] = o;
        contatore++;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getCodice() {
        return codice;
    }

    public String getNominativo() {
        return this.nome + " " + this.cognome;
    }

    public Operazioni getOperazione(int indice) {
        if (indice >= 0 && indice < contatore) {
            return op[indice];
        }
        return null;
    }

    public int getNumeroOperazioni() {
        return contatore;
    }

    public Operazioni[] getPrelievi() {
        Operazioni[] prelievi = new Operazioni[contatore];
        int j = 0;
        for (int i = 0; i < contatore; i++) {
            if (op[i].isPrelievo()) {
                prelievi[j] = op[i];
                j++;
            }
        }
        return prelievi;
    }

    public Operazioni[] getDepositi() {
        Operazioni[] depositi = new Operazioni[contatore];
        int j = 0;
        for (int i = 0; i < contatore; i++) {
            if (op[i].isDeposito()) {
                depositi[j] = op[i];
                j++;
            }
        }
        return depositi;
    }

    @Override
    public String toString() {
        return "ContoCorrente{" +
                "cognome='" + cognome + '\'' +
                ", nome='" + nome + '\'' +
                ", codice='" + codice + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
