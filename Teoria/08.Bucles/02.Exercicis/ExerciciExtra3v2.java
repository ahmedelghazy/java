public class ExerciciExtra3v2 {
    public static void main(String[] args) {
        /*
         * Feu un programa anomenat DibuixarTriangle que llegeixi des del teclat un
         * valor enter i mostri per pantalla un triangle rectangle compost per lletres
         * ‘a’, amb altura igual al valor llegit.
         * Per exemple, si el valor és 5 ha de mostrar:
         */
        int n1 = Utils.llegirEnter("Introdueix l'altura:");
        char lletra = 'a';

        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(lletra);
            }
            System.out.println();
        }
    }
}
