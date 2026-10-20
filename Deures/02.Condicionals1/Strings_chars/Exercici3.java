package Strings_chars;
import java.util.Scanner;
//programa que demani una lletra i digui si és vocal o consonant.
public class Exercici3 {
        public static Scanner text= new Scanner(System.in); //fem una funcio.

        public static String llegirNumero(String missatge) {
           System.out.print(missatge);
           String numero = text.next().toLowerCase();//fa totes les lletres minuscules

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
      /* Versió amb if 
            if(lletra=='a' || lletra=='e' || lletra=='i' || lletra == 'o' || letra == 'u') {
                System.out.println("La lletra és una vocal.");
            } else {
                System.out.println("La lletra és una consonant.");
            }
        */

        /* Versío amb switch
        
            switch(lletra) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':   
                    System.out.println("La lletra és una vocal.");
                    break;
                default:   
                    System.out.println("La lletra és una consonant.");    
            }
        
            switch(lletra) {
                case 'a', 'e', 'i', 'o', 'u':   
                    System.out.println("La lletra és una vocal.");
                    break;
                default:   
                    System.out.println("La lletra és una consonant.");    
            }
            
        */

        /*
            swicth amb boolean

            boolean esVocal = false;

            switch(lletra) {
                case 'a', 'e', 'i', 'o', 'u':   
                    System.out.println("La lletra és una vocal.");
            }
            
            if (esVocal) {
                System.out.println("La lletra és una vocal.");
            } else {
                System.out.println("La lletra és una consonant."); 
            }
        */
//es pot fer amb indexOF