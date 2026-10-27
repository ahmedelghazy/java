package nivell_2;
/*programa que demani un mes a l’usuari com un número (sent el número 1 el mes de gener i el 12 el mes de desembre) 
i mostri per consola els dies que té aquest mes. */
import java.util.Scanner;

public class Exercici3 {
            public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        int num = llegirNumero("Introdueix el numero");
        int num1 = 31;
      switch (num) {
        case 1:
        case 3:
        case 5:
        case 7:
        case 8:
        case 12:
            System.out.println("te 31");
        case 2:
            System.out.println("te 28");
        case 4:
        case 6:
        case 9:
        case 11:
            System.out.println("te 30");
        
      }
    }
}
