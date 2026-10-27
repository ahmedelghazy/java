package nivell_3;

import java.util.Scanner;

public class Exercici1 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("introdueox nota mates");
        double mates = text.nextDouble();
        System.out.println("introdueix nota de fidica");
        double fisica = text.nextDouble();
        System.out.println("introdueix nota quimica");
        double quimica = text.nextDouble();

        double sumaNotes = mates + fisica + quimica;
        double sumaNotes2 = mates + fisica;

        if (mates >= 6.5 && fisica >= 5.5 && quimica >= 5) {
                (sumaNotes >= 19 || sumaNotes2 >= 14)
            System.out.println("estas admes");
        }else{
            System.out.println("no estas admes");
        }
    }
}
