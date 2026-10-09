package Deures.Condicionals1;
/*rograma que demani un número, i si aquest està entre el número 1 i el número 7, 
li digui a quin dia de la setmana correspon  */
import java.util.Scanner;

public class Exercici4 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix un numero");
        int numero = text.nextInt();

        if (numero == 1) {
            System.out.println("Dilluns");
        }else if (numero == 2) {
            System.out.println("Dimarts");
        }else if (numero == 3) {
            System.out.println("Dimecres");
        }else if (numero == 4) {
            System.out.println("Dijous");
        }else if (numero == 5) {
            System.out.println("Divendres");
        }else if (numero == 6) {
            System.out.println("Dissapte");
        }else if (numero == 7) {
            System.out.println("Diumenge");
        }
    }
}
