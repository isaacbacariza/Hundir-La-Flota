

import java.util.Scanner;

public class tutorialRA4 {

    public static void main(String[] args) {

        Scanner llegir = new Scanner(System.in);

        String numvaixell = "";
        int intents = 0;

        String[][] asteriscs = {
            {"*", "*", "*", "*"},
            {"*", "*", "*", "*"},
            {"*", "*", "*", "*"},
            {"*", "*", "*", "*"}
        };

        int fila = (int) (Math.random() * 4);
        int columna = (int) (Math.random() * 4);

String lletres = "ABCD";
        String vaixell = "" + lletres.charAt(columna) + (fila + 1);

        System.out.println("Comença el joc del vaixell!");
        do {

System.out.println("A B C D");
            for (int i = 0; i < asteriscs.length; i++) {
                System.out.print((i + 1) + " ");

                for (int j = 0; j < asteriscs[i].length; j++) {
                    System.out.print(asteriscs[i][j] + " ");
                }

                System.out.println();
            }

            System.out.print("On vols llançar el míssil destructor: ");
            numvaixell = llegir.nextLine().toUpperCase();

            if (numvaixell.matches("[A-D][1-4]")) {

                intents++;

                if (numvaixell.equals(vaixell)) {
                    System.out.println("TOCAT I ENFONSAT. MOLT BÉ NANO!");
                    asteriscs[fila][columna] = "V";

               } else {
    int columnaTirada = numvaixell.charAt(0) - 'A';
    int filaTirada = numvaixell.charAt(1) - '1';

    asteriscs[filaTirada][columnaTirada] = "A";

    System.out.println(numvaixell + " = AIGUA");
}   

            } else {
                System.out.println("Coordenada incorrecta");
            }

        } while (!numvaixell.equals(vaixell));

        System.out.println("  A B C D");

        for (int i = 0; i < asteriscs.length; i++) {
            System.out.print((i + 1) + " ");

            for (int j = 0; j < asteriscs[i].length; j++) {
                System.out.print(asteriscs[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("Posició del vaixell: " + vaixell);
        System.out.println("Nombre d'intents: " + intents);

        llegir.close();
    }
}