public class Exercici2 {
    public static void main(String[] args) {
        /*
         * Programa Java que llegeixi 10 nombres enters per teclat i els guardi en un
         * array. Calcula i mostra la mitjana dels nombres que estiguin en les
         * posicions parells del array.
         */
            Utils.borrarPantalla();
        // declarem l'array i el omplim
        int[] guardar = new int[10];
        for (int i = 0; i < guardar.length; i++) {
            guardar[i] = Utils.llegirEnter("numeros enters");
        }

        // sumem només les posicions parelles
        int suma = 0;
        int quantitat = 0;
        for (int i = 0; i < guardar.length; i++) {
            if (i % 2 == 0) {
                suma += guardar[i];
                quantitat++;
            }
        }

        double mitjana = suma / quantitat;
        System.out.println("La mitjana és " + mitjana);
    }
}