import java.util.Scanner;
public class Exercici3 {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        //demanem les dades
        System.out.println("digues si ets client general, soci, premium o vip");
        String tipusClient = teclat.nextLine();
        switch (tipusClient) {
            case "general":
                // process general client
                break;
            case "soci":
                // process soci client
                break;
            case "premium":
                // process premium client
                break;
            case "vip":
                // process vip client
                break;
            default:
                System.out.println("tipus de client no valid");
                break;
        }

    }
}
