import graphics.Picture;
import java.io.IOException;
import java.util.Scanner;

//Gruppo composto da Baresi, Golam e Wang

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Picture sfondo = new Picture("ProgettoSimpleGraphics/src/casa domotica.jpg");
        sfondo.draw();

        Sistema casa = null;
        try {
            casa = new Sistema();
        } catch (IOException e) {
            System.out.println("Errore nella lettura del file posizioni.txt: " + e);
            return;
        }

        Lampadina l1 = new Lampadina(60, 100, 140);
        l1.setNome("Sala da pranzo");
        casa.aggiungiLampadina(l1);

        Lampadina l2 = new Lampadina(100, 310, 180);
        l2.setPotenza(100);
        l2.setColore("giallo");
        l2.setNome("Salotto");
        casa.aggiungiLampadina(l2);

        Lampadina l3 = new Lampadina(70, 240, 390);
        l3.setColore("giallo");
        l3.setNome("Cucina");
        casa.aggiungiLampadina(l3);

        Lampadina l4 = new Lampadina(65, 450, 380);
        l4.setColore("giallo");
        l4.setNome("Bagno");
        casa.aggiungiLampadina(l4);

        Lampadina l5 = new Lampadina(40, 620, 410);
        l5.setColore("giallo");
        l5.setNome("Studio");
        casa.aggiungiLampadina(l5);

        Lampadina l6 = new Lampadina(60, 240, 580);
        l6.setColore("giallo");
        l6.setNome("Camera 1");
        casa.aggiungiLampadina(l6);

        Lampadina l7 = new Lampadina(60, 580, 590);
        l7.setColore("giallo");
        l7.setNome("Camera 2");
        casa.aggiungiLampadina(l7);

        Lampadina l8 = new Lampadina(40, 570, 220);
        l8.setColore("giallo");
        l8.setNome("Luce terrazza");
        casa.aggiungiLampadina(l8);

        int scelta;
        do {
            System.out.println("\n--- CASA DOMOTICA ---");
            System.out.println("1. Aggiungi nuova lampadina");
            System.out.println("2. Rimuovi una lampadina");
            System.out.println("3. Imposta nome a una lampadina");
            System.out.println("--- SINGOLA LAMPADINA ---");
            System.out.println("4. Accendi una lampadina");
            System.out.println("5. Spegni una lampadina");
            System.out.println("6. Cambia colore a una lampadina");
            System.out.println("7. Aumenta luminosita a una lampadina");
            System.out.println("8. Diminuisci luminosita a una lampadina");
            System.out.println("--- TUTTE LE LAMPADINE ---");
            System.out.println("9. Accendi tutte");
            System.out.println("10. Spegni tutte");
            System.out.println("11. Aumenta luminosita a tutte");
            System.out.println("12. Diminuisci luminosita a tutte");
            System.out.println("13. Cambia colore a tutte");
            System.out.println("14. Mostra elenco lampadine");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            scelta = in.nextInt();
            in.nextLine();

            switch (scelta) {
                case 1:
                    String elencoPos = casa.getElencoPosizioni();
                    System.out.println(elencoPos);

                    if (!elencoPos.contains("Nessuna posizione")) {
                        System.out.print("Scegli il numero della posizione: ");
                        int sceltaPos = in.nextInt();

                        System.out.print("Potenza (1-100): ");
                        int potenza = in.nextInt();
                        in.nextLine();

                        if (casa.aggiungiLampadina(sceltaPos - 1, potenza)) {
                            System.out.println("Lampadina aggiunta!");
                        } else {
                            System.out.println("Posizione non valida.");
                        }
                    }
                    break;

                case 2:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina da rimuovere: ");
                    int numeroRimosso = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaRimossa = casa.getLampadina(numeroRimosso - 1);
                    if (lampadinaRimossa != null) {
                        casa.rimuoviLampadina(lampadinaRimossa);
                        System.out.println("Lampadina rimossa.");
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 3:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina a cui dare il nome: ");
                    int numeroNome = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaNome = casa.getLampadina(numeroNome - 1);
                    if (lampadinaNome != null) {
                        System.out.print("Nuovo nome: ");
                        String nuovoNome = in.nextLine();
                        lampadinaNome.setNome(nuovoNome);
                        System.out.println("Nome aggiornato!");
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 4:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina da accendere: ");
                    int numeroAccesa = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaAccesa = casa.getLampadina(numeroAccesa - 1);
                    if (lampadinaAccesa != null) {
                        lampadinaAccesa.accendi();
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 5:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina da spegnere: ");
                    int numeroSpenta = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaSpenta = casa.getLampadina(numeroSpenta - 1);
                    if (lampadinaSpenta != null) {
                        lampadinaSpenta.spegni();
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 6:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina a cui cambiare colore: ");
                    int numeroColore = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaColore = casa.getLampadina(numeroColore - 1);
                    if (lampadinaColore != null) {
                        System.out.print("Nuovo colore (rosso, giallo, verde, arancio, rosa, blu): ");
                        String coloreScelto = in.nextLine();
                        lampadinaColore.setColore(coloreScelto);
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 7:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina a cui aumentare luminosita: ");
                    int numeroAumenta = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaAumenta = casa.getLampadina(numeroAumenta - 1);
                    if (lampadinaAumenta != null) {
                        lampadinaAumenta.aumentaLuminosita();
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 8:
                    System.out.println(casa);
                    System.out.print("Numero della lampadina a cui diminuire luminosita: ");
                    int numeroDiminuisci = in.nextInt();
                    in.nextLine();
                    Lampadina lampadinaDiminuisci = casa.getLampadina(numeroDiminuisci - 1);
                    if (lampadinaDiminuisci != null) {
                        lampadinaDiminuisci.diminuisciLuminosita();
                    } else {
                        System.out.println("Numero non valido.");
                    }
                    break;

                case 9:
                    casa.accendiTutte();
                    break;

                case 10:
                    casa.spegniTutte();
                    break;

                case 11:
                    casa.aumentaLuminosita();
                    break;

                case 12:
                    casa.diminuisciLuminosita();
                    break;

                case 13:
                    System.out.print("Nuovo colore per tutte: ");
                    String nuovoColore = in.nextLine();
                    casa.cambiaColoreTutte(nuovoColore);
                    break;

                case 14:
                    System.out.println(casa);
                    break;

                case 0:
                    System.out.println("Uscita...");
                    break;

                default:
                    System.out.println("Scelta non valida.");
                    break;
            }
        } while (scelta != 0);

        in.close();
    }
}
