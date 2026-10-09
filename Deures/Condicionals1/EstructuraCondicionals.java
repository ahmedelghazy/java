package Deures.Condicionals1;

import java.util.Scanner;

public class EstructuraCondicionals {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);

        // Llegeix les dades d'entrada
        System.out.print("Escriu un numero: ");
        int num1 = teclat.nextInt();

        System.out.println();

        // Declara el valor de numero2
        System.out.print("Escriu un numero: ");
        int num2 = teclat.nextInt();

        // Calcula el resultat
        int gran = num1;
        int petit= num2;
        
        if (num1<num2){
            gran = num2;
            petit = num1;
        }

        // Mostra el resultat
        if (gran==petit) {
            System.out.println("Els dos números són iguals");
        } else {
            System.out.println("El " + gran + " es mes gran que el " + petit);
        }
    }


}
