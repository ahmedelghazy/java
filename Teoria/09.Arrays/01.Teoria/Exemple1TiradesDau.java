/*
    Programa que simula 100 tirades d'un dau i compta quants cops surt cada cara */

public class Exemple1TiradesDau {

    /**
     * Funció que simula 100 tirades d'un i guarda en un array quants cops surt cada
     * cara
     *
     * @param cares
     */
    public static void tirades(int [] cares) {

        // Genera 100 tirades aleatòries i compta quants cops surt cada cara del dau
        for (int i = 0; i < 100; i++) {
            int cara = Utils.generarNumeroAleatori(1, 6);
            cares[cara-1]++;
        }
    }


    /**
     * Escriu per la consola quants cops a sortit cada cara d'un dau
     *
     * @param cares array d'enters amb les tirades de les cares d'un dau
     */
    public static void escriureTirades(int[] cares) {

        // Recorre l'array i escriu el valor dels seus elements
        for (int i = 0; i < cares.length; i++) {
            System.out.println("La cara " + (i + 1) + " ha sortit " + cares[i] + " vegades.");
        }
    }

    /**
     * Calcula la suma de les tirades d'un dau
     *
     * @param cares array d'enters amb les tirades de les cares d'un dau
     * @return suma del número de tirades
     */
    public static int calcularSumaTirades(int[] cares) {

        int suma = 0;
        for (int i = 0; i < cares.length; i++) {
            suma += cares[i];
        }

        return suma;
    }

    public static void main(String[] args) {

        Utils.borrarPantalla();

        // Declara un array de 6 elements enters inicialitzats a 0
        int[] numCara = new int[6];

        tirades(numCara);

        // Mostra quants cops ha sortit cada cara
        Utils.borrarPantalla();
        escriureTirades(numCara);

        // Calcula la suma de totes les tirades
        System.out.println("\nNúmero de tirades: " + calcularSumaTirades(numCara));
    }

}
