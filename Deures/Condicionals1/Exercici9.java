import java.util.Scanner;
/* programa que demani els anys treballats d’un treballador que cobra 40.000 euros anuals 
i digui el sou que li correspon segons els següents criteris: */
public class Exercici9 {
    public static void main(String[] args) {
        System.out.println("introdueixels anys treballats");
        Scanner text = new Scanner(System.in);
        double anys = text.nextInt();
        final double sou = 40.000;
        if (anys <= 10) {
            System.out.println("reps un augment del 10%"+ sou * 0.10);
        }else if (anys > 10 || anys <= 5) {
            System.out.println("reps un augment del 7%" + sou * 0.7);
        }
    }
}
