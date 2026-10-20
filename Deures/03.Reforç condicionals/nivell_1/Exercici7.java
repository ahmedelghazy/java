package nivell_1;
//programa que demani un número a l’usuari i retorni “OK” si el número és divisible per 5 però no per 11, i retorni “KO” en cas contrari.

import java.util.Scanner;

public class Exercici7 {
            public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        int num = llegirNumero("introdueix un numero");

        if (num % 5 == 0) {
            System.out.println("OK");
        }else if (num % 5 ==0 && num % 11 != 0 ) {
            System.out.println("KO");
        }
    }
}
