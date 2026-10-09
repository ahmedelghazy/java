/*Demana a l'usuari la base i l'altura (enters) d'un triangle (demana cada un per separat).
 Calcula l'àrea del triangle utilitzant la següent fórmula: */
import java.util.Scanner;

public class Exercici2 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix la base dun triangle (enter)");
        int base;
        base = text.nextInt();
        System.out.println("Ara introdueix l'altura(enter)");
        int altura;
        altura = text.nextInt();
        //area = base × height / 2
        double area = (double)(base * altura) /2;
         System.out.println("l'area del triangle es" + area);




    }
}
