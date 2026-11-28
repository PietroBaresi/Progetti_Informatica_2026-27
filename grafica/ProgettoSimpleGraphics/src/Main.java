import graphics.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int scelta;
        Scanner in = new Scanner(System.in);
        Lampadina l = new Lampadina(10);


        do{
            scelta = in.nextInt();
            switch (scelta){
                case 1:
                    l.setColore("blu");
                    l.accendiTutte();
                    break;
                case 2:
                    l.setColore("rosA", 3);
                    l.accendi(3);
                    break;
                case 3:
                    l.spegniTutte();
                    break;
                case 4:
                    l.setNome("cucina", 4);
                    break;
                case 5:
                    l.setPotenza(50, 2);
                    break;
                case 6:
                    l.aumentaLuminosita();
                    break;
                case 7:
                    l.diminuisciLuminosita();
                    break;
                case 8:
                    System.out.println(l);
                    break;
            }

        }while (scelta != 0);

    }
}
