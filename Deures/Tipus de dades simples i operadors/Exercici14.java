import java.util.Scanner;

public class Exercici14 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("escriu dos nombres enters i et mostrare el quosient i el residu");
        int enter1 = text.nextInt();
        int enter2 = text.nextInt();
        int quosient = enter1 / enter2;
        int residu = enter1 % enter2;
    System.out.println(quosient);
    System.out.println(residu);

    }
}
