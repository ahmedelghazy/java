package nivell_1;
import java.util.Scanner;
//programa que demani un número a l’usuari i digui si és positiu o negatiu.
public class Exercici2 {
        public static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String missatge) { //fem una funcio
           System.out.print(missatge);
           int numero = teclat.nextInt();

           return numero;
    }
    public static void main(String[] args) { //introdueix les dades
        int num1 = llegirNumero("Introdueix el numero1");
        if (num1 < 0) { //fem l'operacio
            System.out.println("nuemro negatiu");
        }else{
            System.out.println("numero positiu");
        }

    }
}
