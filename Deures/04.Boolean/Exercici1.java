//Demana l'edat a l'usuari i crea una expressió (booleana) que emmagatzemi si la persona pot entrar a la discoteca.

import java.util.Scanner;

public class Exercici1 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("introdueix la teva endad");
        int edad = text.nextInt(); //Llegim un número enter

        boolean entrar = edad >= 18; // Guardem el resultat de l'expressió booleana
        
        if (entrar) { //Avaluem la variable booleana
            System.out.println("Pots entrar");
        }else{
            System.out.println("ecara no");
        }

    }
}
