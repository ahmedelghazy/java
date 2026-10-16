import java.util.Scanner;
    //programa que demani hora, minuts i segons i digui quina hora, minuts i segons serà quan hagi passat un segon més.

public class Exercici12 {

    public static Scanner text= new Scanner(System.in); //fem una funcio.

        public static int llegirNumero(String missatge) {
           System.out.print(missatge);
           int numero = text.nextInt();

           return numero;
    }
    public static void main(String[] args) {
        int hora = llegirNumero("Introdueix l'hora"); //creem variable i li diem que introdueixi les dades.
        int minuts = llegirNumero("introdueix els minuts");
        int segons = llegirNumero("introdueix segons");

}
}
