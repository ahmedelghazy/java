package nivell_2;
/* programa que demani un número i retorni per la consola el valor 1 
si el número és positiu, el valor zero si el número és zero i el valor -1 si el número és negatiu. */
import java.util.Scanner;

public class Exercici1 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix el numero");
        int num = text.nextInt();
        int resulatat =0;
        if (num > 0) {
            resulatat = 1;
        }else if (num < 0) {
            resulatat = -1;
        }
        System.out.println(resulatat);
    }
}

