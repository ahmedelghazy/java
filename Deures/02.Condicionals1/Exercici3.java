//programa que demani un nombre enter i determini si és múltiple de 2 i/o de 5.
import java.util.Scanner;

public class Exercici3 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix un nombre enter");
        int nombre = text.nextInt(); // creem la variable 
       
        System.out.print("Introdueix un nombre enter: ");
        int num = text.nextInt();

        if (num % 2 == 0 || num % 5 == 0) { // mirem si el nombre introduit es divisible per 2 o peer 5
            System.out.println("És múltiple de 2 i de 5");
        } else if (num % 2 == 0) { // si es divisible per 2
            System.out.println("És múltiple de 2");
        } else if (num % 5 == 0) { //sino sera divisible per 5
            System.out.println("És múltiple de 5");
        } else {
            System.out.println("No és múltiple ni de 2 ni de 5");
        }
    }
}