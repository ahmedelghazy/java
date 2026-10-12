import java.util.Scanner;
/* programa que demani un import sense impostos, i ens digui l'import aplicant els impostos, 
si és major de 15000 se li aplicarà un 16% d’impostos, en cas contrari un 10%. */
public class Exercici8 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix un import sense impostos"); 
        int preu = text.nextInt(); // li demanem les dades
        final double IMPOST1 = 0.16; //com el impost no cambia fem un final
        final double IMPOST2 = 0.10;

    }
}
