import java.util.Scanner;
public class deberes3 {
    public static void main(String[] args) {
        // i despres un altra programa que llegeixi ledad i despres el nom
        Scanner teclat = new Scanner(System.in);
        String nom;
        int edad;
        System.out.print("introdueix el teu nom i l'edad");
        edad= teclat.nextInt();
        nom = teclat.next();
        System.out.println("la teva edad es" +  " " + edad + " " + "i el teu nom es" + nom);

    }
}
//programa que llegeixi l'edad i despres el nom: