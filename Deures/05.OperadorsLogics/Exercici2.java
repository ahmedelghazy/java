import java.util.Scanner;

public class Exercici2 {
    public static Scanner teclat = new Scanner(System.in);

    public static String llegirText(String missatge) {
        System.out.print(missatge);
        return teclat.next();
    }

    public static void main(String[] args) {
        String paraula1 = "Arxiu";
        String paraula2 = "Buscar";
        String paraula3 = "Sortir";

        String demanar = llegirText("Introdueix alguna paraula de la llista: ");

        if (demanar.equals(paraula1) || demanar.equals(paraula2) || demanar.equals(paraula3)) {
            
            System.out.println("Sí que hi és.");
        } else {
            System.out.println("Error: la paraula no està a la llista.");
        }
    }
}