
/*rograma que demani un número, i si aquest està entre el número 1 i el número 7, 
li digui a quin dia de la setmana correspon  */

import java.util.Scanner;

public class Exercici4Switch {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.print("Introdueix un numero: ");
        int numero = text.nextInt(); // introdueix un numero relacionat amb el dia de la semana

        /*
         * if (numero == 1) { //fem el calcul
         * System.out.println("Dilluns");
         * }else if (numero == 2) {
         * System.out.println("Dimarts");
         * }else if (numero == 3) {
         * System.out.println("Dimecres");
         * }else if (numero == 4) {
         * System.out.println("Dijous");
         * }else if (numero == 5) {
         * System.out.println("Divendres");
         * }else if (numero == 6) {
         * System.out.println("Dissapte");
         * }else if (numero == 7) {
         * System.out.println("Diumenge");
         * }else{
         * System.out.println("no coinsiteix");
         * }
         */

        switch (numero) {
            case 1:
                System.out.println("Dilluns");
                break;
            case 2:
                System.out.println("Dimarts");
                break;
            case 3:
                System.out.println("Dimecres");
                break;
            case 4:
                System.out.println("Dijous");
                break;
            case 5:
                System.out.println("Divendres");
                break;
            case 6:
                System.out.println("Dissabte");
                break;
            case 7:
                System.out.println("Diumenge");
                break;
            default:
                System.out.println("no coinsiteix");
        }


        // Mostra si és dia festiu o laborable
        switch (numero) {
            case 1:
            case 2:
            case 3:                
            case 4:                
            case 5:
                System.out.println("laborable");
                break;
            case 6:                
            case 7:
                System.out.println("festiu");
                break;
            default:
                System.out.println("no coinsiteix");
        }

    }
}
