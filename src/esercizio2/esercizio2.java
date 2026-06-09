package esercizio2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class esercizio2 {
    static void main(String[] args) {

        System.out.println("***** Creo la sequenza *****");
        List<Integer> numeriOrdinati = creaListaOrdinata(10);
        System.out.println("Sequenza ordinata :" + " " + numeriOrdinati);

        System.out.println("***** Sequenza al contrario *****");
        List<Integer> listaCompleta = creaListaSpeculare(numeriOrdinati);
        System.out.println("Sequenza ordinata e invertita:" + " " + listaCompleta);

        System.out.println("***** Indici Pari e Dispari *****");
        System.out.println("***Indici Pari***");
        visualizzaPosizioni(listaCompleta, true);
        System.out.println("***Indici Dispari***");
        visualizzaPosizioni(listaCompleta, false);
    }

    // METODI

    // Metodo per creare una lista ordinata
    public static List<Integer> creaListaOrdinata(int n) {
        List<Integer> numeri = new ArrayList<>();
        Random casuale = new Random();

        for (int i = 0; i < n; i++) {
            numeri.add(casuale.nextInt(101));
        }

        Collections.sort(numeri);

        return numeri;
    }

    // Metodo per generare la lista con ordine inverso
    public static List<Integer> creaListaSpeculare(List<Integer> listaOriginale) {

        // duplico la lista ottenuta in precedenza
        List<Integer> listaFinale = new ArrayList<>(listaOriginale);

        // creo la versione invertita della lista
        List<Integer> listaCapovolta = new ArrayList<>(listaOriginale);
        Collections.reverse(listaCapovolta);

        // aggiungo la lista invertita a quella duplicata
        listaFinale.addAll(listaCapovolta);

        return listaFinale;

    }

    // Metodo per visualizzare elementi in posizioni pari e dispari
    public static void visualizzaPosizioni(List<Integer> lista, boolean mostraPari) {

        int partenza = mostraPari ? 0 : 1; // 0 (true) per pari, 1 (false) per dispari

        System.out.print("[ ");
        for (int i = partenza; i < lista.size(); i += 2) {
            System.out.print("Indice " + i + ": " + lista.get(i) + ", ");
        }
        System.out.println("]");
    }

}
