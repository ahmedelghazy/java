import java.util.Scanner;

public class Exercici2 {

    static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String message){
        System.out.print(message);
        return teclat.nextInt();
    }

    public static void main(String[] args) {
        //Fes un programa que demani una coordenada (x,y) i digui si aquesta coordenada es troba en el primer, segon, tercer o quart quadrant.

        //demanem les cordenades
        int coordenadaX = llegirNumero("Introdueix un numero del 1 al 10 positiu o negatiu: ");
        int coordenadaY = llegirNumero("Introdueix un numero del 1 al 10 positiu o negatiu: ");

        //creem les variables dels cuadrants
        int quadrant = 0;   // Indica quandrat "erroni"

        // Busca quin és quadrant en funció de les coordenades
        if (coordenadaX > 0 && coordenadaY > 0) {
            quadrant = 1;
        } else if (coordenadaX <0 && coordenadaY > 0) {
            quadrant = 2;
        } else if (coordenadaX < 0 && coordenadaY < 0) {
            quadrant = 3;
        }else if (coordenadaX > 0 && coordenadaY < 0) {
            quadrant = 4;
        }

        // Mostra el resultat
        if (quadrant != 0){
            System.out.println("(" +  coordenadaX + ", " + coordenadaY + ") es troben al cuadrant " + quadrant);
        } else {
             System.out.println("(" +  coordenadaX + ", " + coordenadaY + ") NO es troben a cap cuadrant ");
        }

    }
}