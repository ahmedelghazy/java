package Strings_chars;
import java.util.Scanner;
//programa que demani una lletra i digui si és vocal o consonant.
public class Exercici3 {
        public static Scanner text= new Scanner(System.in); //fem una funcio.

        public static String llegirNumero(String missatge) {
           System.out.print(missatge);
           String numero = text.next();

           return numero;
    }
    public static void main(String[] args) {
    String lletra = llegirNumero("Introdueix la la lletra");

    if (lletra.equals("a")) { //fem el calcul de la vocal
        System.out.println("es vocal");
    }else if (lletra.equals("e")) {
        System.out.println("es vocal");
    }else if (lletra.equals("i")) {
        System.out.println("es vocal");
    }else if (lletra.equals("o")) {
        System.out.println("es vocal");
    }else if (lletra.equals("u")) {
        System.out.println("es vocal");
    }else{
        System.out.println("es consonant"); //Sino es consonant
    }
    }
}
