/*
    Programa que llegeix una nota entera i mostra el nom equivalent
*/

import java.util.Scanner;

public class Exemple2 {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        // Llegeix una nota de teclat
        System.out.print("Nota: ");
        int nota = teclat.nextInt();

        /* Verisió llarga: una estructura if-else dintre d'un else 
        if (nota<5) {
            System.out.println("INSUFICIENT");        
        } else {
            // Nota >=5
            if (nota<6) {
                // nota >= 5 i <6
                System.out.println("SUFICIENT");
            } else {
                // nota >=6
                if (nota<7) {
                    // nota>=6 i <7
                    System.out.println("Be");
                } else {
                    // nota >=7
                    if (nota<9) {
                        // nota >=7 i <9
                        System.out.println("NOTABLE");
                    }
                    else {
                        // nota >=9
                        if (nota<10) {
                            System.out.println("Excel·lent ");
                        } else {
                            // nota = 10
                            System.out.println("MH");
                        }
                    }
                }
            } */


        if (nota<5) {
            System.out.println("INSUFICIENT");        
        } else if (nota<6) {
            // nota >= 5 i <6
            System.out.println("SUFICIENT");
        } else if (nota<7) {
            // nota>=6 i <7
            System.out.println("Be");
        } else if (nota<9) {
            // nota >=7 i <9
            System.out.println("NOTABLE");
        } else if (nota<10) {
            System.out.println("Excel·lent ");
        } else {
            // nota = 10
            System.out.println("MH");
        }
                       
        System.out.println("S'ACABÓ !!");        
    }
}