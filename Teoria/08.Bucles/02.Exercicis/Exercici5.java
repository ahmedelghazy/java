public class Exercici5 {
    public static void main(String[] args) {
        // Donats dos nombres enters n1 i n2 amb n1 < n2, calcula quants parells hi ha dins de l’interval [n1 , n2].

        int n1 = Utils.llegirEnter("Introdueix numero1");
        int n2 = Utils.llegirEnter("Introdueix numero2");
        int comptador = 0; // Variable per comptar els nombres parells

        for (int i = n1; i <= n2; i++) {
            if (i % 2 == 0) {
                comptador++; // Incrementem el comptador si és parell
            }
        }

        // Mostrem el resultat final fora del bucle
        System.out.println("parells hi ha dins de l'interval [" + n1 + " - "  + n2 + "]."+ "-" + comptador);
    }
}