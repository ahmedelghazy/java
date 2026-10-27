package nivell_3;

import java.util.Scanner;

/*2. Escriu un programa que demani la temperatura ($t$) en graus centígrads i mostri un missatge segons els següents barems:
    1. $t$ sota 0 → congelat
    2. $t$ entre 0 i 10 → molt fred
    3. $t$ entre 10 i 20 → fred
    4. $t$ entre 20 i 30 → agradable
    5. $t$ entre 30 i 40 → calorós
    6. $t$ major de 40 → tòrrid */
public class Exercici2 {
        static Scanner teclat = new Scanner(System.in);

    public static int llegirNumero(String message){
        System.out.print(message);
        return teclat.nextInt();
    }
    public static void main(String[] args) {
        int t = llegirNumero("introdueix la temperatura en graus centigrads");
        String resultat = "torrid";

        if (t < 0) {
            resultat = "congelad";
        }else if (t < 10) {
            resultat = "mult fred";
        }else if (t < 20) {
            resultat = "fred";
        }else if (t < 30) {
            resultat = "agradable";
        }else if (t < 40) {
            resultat = "caloros";
        }
        
        System.out.println(resultat);
    }
}
