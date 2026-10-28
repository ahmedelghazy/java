package Exercicis;

import java.util.Scanner;

public class Exercici2 {
    public static void main(String[] args) {
Scanner teclat = new Scanner(System.in);

        // Demanar el tipus de client
        System.out.print("Tipus de client: ");
        String tipusClient = teclat.nextLine();

        boolean tipusClientCorrecte = false;
        // Comprovar tipus de client
        switch (tipusClient.toLowerCase()) {
            case "general", "soci", "premium", "vip":
                tipusClientCorrecte = true;
        }

        // Si és incorrecte --> error
        if (!tipusClientCorrecte) {
            System.out.println("Tipus client no vàlid !!!!");
        } else {
            // Si és correcte -->
            //  demanar preu compra
            System.out.print("Preu de la compra: ");
            double preuCompra = teclat.nextDouble();

            // calcular resultats
            double descompte = 0;

            switch (tipusClient.toLowerCase()) {
                case "soci":
                    descompte= 0.1;
                    break;
                  case "premium":
                    descompte= 0.2;
                    break;
                  case "vip":
                    descompte= 0.3;
            }

            // Mostra el resultats
            System.out.println();
            System.out.println("Client: " + tipusClient);
            System.out.println("Preu de la compra: " + preuCompra);

            // Calcula el descompte de la compra
            double descompteCompra = preuCompra*descompte;
            System.out.println("Descompte per " + tipusClient + ": " + descompteCompra);
            System.out.println("Preu final: " + (preuCompra - descompteCompra));
        } // else
    }
}
