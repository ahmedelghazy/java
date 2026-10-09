package ReforçCondicionals;

import java.util.Scanner;
//programa que demani dos números a l’usuari i digui si són iguals o no.
public class Exercici1 {
    public static void main(String[] args) {
        Scanner text =new Scanner(System.in);
        System.out.println("Posa dos numeros"); //demanem dos numeros
        int numero1 = text.nextInt(); //creem dos variables numero
        int numero2 = text.nextInt();
        
        if (numero1 == numero2) { // fem un if que digui si son iguals
            System.out.println("Son iguals");
        }
        else{ // si no son iguals
            System.out.println("No son iguals");
        }

    }
}
