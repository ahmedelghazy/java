/**
 * Programa per llegir l'alçada de N persones i calcular l'alçada mitjana.
 * Calcular quantes persones tenen una alçada superior a la mitjana i quantes tenen una alçada inferior a la mitjana.
 * Exercici3
 */
public class Exercici3 {
    public static void main(String[] args) {
        //fem una array per guardar les alçades de les persones i una variable per guardar la suma de totes les alçades
        double alçada = 0;
        int n = Utils.llegirEnter("nombre de persones");
        double[] a = new double[n];
        //fem un bucle per llegir les alçades de les persones i guardar-les a l'array
        for (int i = 0; i < n; i++) {
            a[i] = Utils.llegirDecimal("alçacda");
            alçada += a[i];
        }
        //calculem la mitjana d'alçada i inicialitzem les variables per comptar les persones amb alçada superior i inferior a la mitjana
        double mitjana = alçada / n;
        int superiors = 0;
        int inferiors = 0;
        //fem un bucle per comptar les persones amb alçada superior i inferior a la mitjana
        for (int i = 0; i < n; i++) {
            if (a[i] > mitjana) {
                superiors++;
            } else if (a[i] < mitjana) {
                inferiors++;
            }
        }
        System.out.println("Alçada mitjana: " + mitjana);
        System.out.println("Persones amb alçada superior a la mitjana: " + superiors);
        System.out.println("Persones amb alçada inferior a la mitjana: " + inferiors);
    }
}
