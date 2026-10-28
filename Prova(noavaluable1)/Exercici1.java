package Exercicis;

import java.util.Scanner;

public class Exercici1 {
        public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        System.out.println("--- MENU DEL DIA ---");
        System.out.println("1. Pizza");
        System.out.println("2 Hamburgesa");
        System.out.println("3. Amanida");
        System.out.println("4.Pasata");
        int selecciona = llegirNumero("introdueix el numero");
        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int num4 = 0;
        //millor si es fa amb switch

        if (num1 == 1) {
            System.out.println("has escollit pizza");
        }else if (num2 == 2) {
            System.out.println("has escollit: Hamburgesa");

        }else if (num3 == 3) {
            System.out.println("has escollit Amanida");

        }else if (num4 == 4) {
            System.out.println("has escollit: Pasta");
        }else{
            System.out.println("introdueix un numero valid");
        }
    }
}
