package nivell_1;
//programa que demani dos números a l’usuari i digui si són iguals o no.

import java.util.Scanner;

public class Exercici1 {
        public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) { //introdueix les dades
        int num1 = llegirNumero("introdueix el primer numero");
        int num2 = llegirNumero("introdueix el sogon numero");
        if (num1 == num2) { //fem l'operacio
            System.out.println("son iguals");
        }else{
            System.out.println("no son iguals");
        }
    }       
}
