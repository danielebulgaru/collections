package esercizio1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class esercizio1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("***** Digita il numero di termini da inserire *****");
        int quantitaTermini = Integer.parseInt(scanner.nextLine());

        Set<String> terminiUnici = new HashSet<>();
        Set<String> terminiRipetuti = new HashSet<>();

        System.out.println(" Inserisci i" + " " + quantitaTermini + " " + "termini:");
        for (int i = 0; i < quantitaTermini; i++) {
            System.out.println("Termine" + " " + (i + 1) + ":");
            String termine = scanner.nextLine();

            if (!terminiUnici.add(termine)) {
                terminiRipetuti.add(termine);
            }
        }

        System.out.println("Termini ripetuti:" + " " + terminiRipetuti);
        System.out.println("Il numero di termini unici è :" + " " + terminiUnici.size());
        System.out.println("Elenco dei termini unici:" + " " + terminiUnici);

    }
}
