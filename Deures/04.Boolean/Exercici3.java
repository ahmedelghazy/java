import java.util.Scanner;

public class Exercici3 {
    public static void main(String[] args) {
         Scanner text = new Scanner(System.in); //demanem les dades
         System.out.println("ets estudiant?");
         boolean estudiant = text.nextBoolean();
         System.out.println("ets professor??");
         boolean profe = text.nextBoolean();
         boolean classe = false; // inisialitzem la varaiable classe
         
         if (profe) { //mirem si el professor va amb la classe
            System.out.println("Vas amb la classe??");
            classe = text.nextBoolean();
         }
         System.out.println("QUINA ES LA TEVA EDAD"); //demanem l'edad 
         int edad = text.nextInt();

         boolean PotsEntrarSensePagar = (estudiant && edad > 18) || (profe && classe); //creem el boolen per veure quins poden entrar

         if (!PotsEntrarSensePagar) { //si es falsa que retorni no pero si es cert que roterni si
            System.out.println("No pots entrar gratuïtament.");
        } else {
            System.out.println("SI pots entrar gratuïtament");
        }














        /* Segona estructura amb l'expressió directament
        if (!((estudiant && edad < 25) || (profe && classe))) {
            System.out.println("No pots entrar gratuïtament.");
        } else {
            System.out.println("Sí, pots entrar gratuïtament.");
        }
*/
    }
}
