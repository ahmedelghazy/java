import java.util.Scanner;

public class Exercici12 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);

        System.out.print("Hora: ");
        int hora = text.nextInt();
        System.out.print("Minuts: ");
        int minuts = text.nextInt();
        System.out.print("Segons: ");
        int segons = text.nextInt();

        segons++;

        if (segons == 60) {
            segons = 0;
            minuts++;
        }
        if (minuts == 60) {
            minuts = 0;
            hora++;
        }
        if (hora == 24) {
            hora = 0;
        }

        System.out.println("Passat un segon seran les " + hora + " hores, " + minuts + " minuts i " + segons + " segons.");
         System.out.printf("En 1 segon sera %02d:%02d:%02d", hora, minuts, segons); //li dius que el entera de tenir dos digit per a decimal es f
    }
}