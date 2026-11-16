public class PedraPaerTisores {
    public static void main(String[] args) {
        /*
         * El joc és per 2 jugadors. El guanyador del joc serà el primer que guanya 3
         * tirades.
         * Escriu un programa que pregunti a cada jugador la seva jugada, mostri el
         * marcador després de cada tirada, i acabi quan un d'ells hagi guanyat 3
         * tirades. Els jugadors han d'indicar la seva jugada
         * escrivint tisora, paper o pedra.
         */
        int punts1 = 0;
        int punts2 = 0;

        do {
            String jugador1 = Utils.llegirString("jugador1");
            String jugador2 = Utils.llegirString("jugador2");
            // mirem si la tirada es igual
            if (jugador1.equals(jugador2)) {
                System.out.println("empat");
                // sino es igual
            } else if (jugador1.equals("pedra") && jugador2.equals("paper")
                    || jugador1.equals("paper") && jugador2.equals("pedra")
                    || jugador1.equals("tisores") && jugador2.equals("paper")) {
                System.out.println("punt per al jugador 1");
                punts1++;
            } else {
                System.out.println("punt per al jugador 2");
                punts2++;
            }
            // tepenent dels punts
        } while (punts1 == 3 || punts2 == 3);
        if (punts1 == 3) {
            System.out.println("guanya el jugador 1");
        } else {
            System.out.println("guanya el jugador 2");
        }

    }
}
