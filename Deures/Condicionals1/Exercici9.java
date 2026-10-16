import java.util.Scanner;
//rograma que demani els anys treballats d’un treballador que cobra 40.000 euros anuals i digui el sou que li correspon 
public class Exercici9 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.print("Introdueix els anys treballats: ");
        int anys = text.nextInt();
        final double SOU = 40000;
        double souFinal;

        if (anys >= 10) {
            souFinal = SOU * 1.10;
            System.out.println("Portes 10 anys o més, et correspon un augment del 10%");
        } else if (anys >= 5) {
            souFinal = SOU * 1.07;
            System.out.println("Et correspon un augment del 7%");
        } else if (anys >= 3) {
            souFinal = SOU * 1.03;
            System.out.println("Et correspon un augment del 3%");
        } else {
            souFinal = SOU;
            System.out.println("No et correspon cap augment");
        }

        System.out.println("El teu sou és de " + souFinal + " euros");
    }
}