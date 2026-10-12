import java.util.Scanner;
//programa que demani 3 números i digui si el tercer correspon a la multiplicacio del primer i el segon.
public class Exercici7 {

    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.println("Introdueix tres nombres"); 
        int num1 = text.nextInt(); // creem les variables
        int num2 = text.nextInt();
        int num3 = text.nextInt();
        
        if (num3 == num1 * num2) { // fem el calcul 
            System.out.println("El tercer número correspon a la suma del primer i el segon.");

        }else{
            System.out.println("No correspon adeu");
        }
    }
}