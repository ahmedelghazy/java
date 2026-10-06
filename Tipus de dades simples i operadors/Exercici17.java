import java.util.Scanner; 

public class Exercici17 { 
    public static void main(String[] args) { 
        // passar de minuts a setmanes, dies, hores i minuts
        Scanner teclat = new Scanner(System.in); 

        System.out.print("Introdueix un nombre de minuts: "); 
        int minuts = teclat.nextInt(); 

        int setmanes = minuts / 10080; 
        minuts = minuts % 10080; // ens quedem amb els minuts que sobren després de treure les setmanes

        int dies = minuts / 1440; 
        minuts = minuts % 1440; // ens quedem amb els minuts que sobren després de treure els dies

        int hores = minuts / 60;
        minuts = minuts % 60; // ens quedem amb els minuts que sobren després de treure les hores

        System.out.println(setmanes + " setmanes, " + dies + " dies, " + hores + " hores i " + minuts + " minuts"); // mostrem el resultat
    } 
} 