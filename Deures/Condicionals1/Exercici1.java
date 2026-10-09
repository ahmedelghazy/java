package Deures.Condicionals1;
/* programa que demani tres números per
 pantalla i desi el número més gran en una variable anomenada gran
  i el més petit en una variable anomenada petit. */
import java.util.Scanner;

public class Exercici1 {
    public static void main(String[] args) {
      //llegeix les dades entrada
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix dos numeros"); //demanem dos numeros
        int numero1 = text.nextInt(); // introdueix els numeros
        int numero2 = text.nextInt();
       
        if (numero1 < numero2) { //fem un condicional de si es me spetit el numero1
            int gran = numero2;
            int petit = numero1;
            System.out.println("El mes petit es" + petit + "i el mes gran es" + gran);
        }else if (numero2 < numero1) { // i un else si es mes gran el numero1
            int petit = numero1;
            int gran = numero2;
            System.out.println("El mes petit es" + petit + "i el mes gran es" + gran);
        }
            
    }
}

