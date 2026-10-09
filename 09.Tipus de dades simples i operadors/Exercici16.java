import java.util.Scanner; 

public class Exercici16 { 
    public static void main(String[] args) { 
        // passar de segons a hores, minuts i segons
        Scanner teclat = new Scanner(System.in); 

        System.out.print("Introdueix un nombre de segons: "); 
        int segons = teclat.nextInt(); // llegim el nombre de segons i el guardem a la variable

        int hores = segons / 3600; // divisió entera: cada hora són 3600 segons
        segons = segons % 3600; // ens quedem amb els segons que sobren després de treure les hores

        int minuts = segons / 60; // fem una dicisio amb els minuts que ens han quedad amb les hores 
        segons = segons % 60; // ens quedem amb els segons que sobren després de treure els minuts

        System.out.println(hores + " hores, " + minuts + " minuts i " + segons + " segons"); // mostrem el resultat

        
    } 
} 