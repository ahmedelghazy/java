package Deures.Condicionals1;
//programa que demani un número i digui si és parell o senar.
import java.util.Scanner;

public class Exercici2 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("introdueix un numero");
        
        int numero = text.nextInt(); //creem la variable mentre introdueix el numero
        if (numero % 2 == 0) { // diem si el residu de dividir entre dos es 0 es parell
            System.out.println("es parell");
        }else{
            System.out.println("Es senar"); // sino es senar
        }
    }

}
