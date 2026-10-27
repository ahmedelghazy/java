package Exercicis;

import java.util.Scanner;

public class Exercici2 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        String client = "genral";
        double descompte = 0;
        double descompte2 = 0.10;
        double descompte3 = 0.20;
        double descompte4 = 0.30; 
        System.out.println("Tipus de client");
        if (client.equals("general")) {
            System.out.println("Preu de la compra");
            int compra = teclat.nextInt();
            System.out.println("Client General");
            System.out.println("preu de compra"+ compra);
            System.out.println("Descompte per soci" + descompte);
        }else if (client.equals("soci")) {
            
        } 
        {

            
        }
    }
}
