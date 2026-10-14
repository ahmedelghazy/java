import java.util.Scanner;
//programa que demani dia, mes i any, i digui si la data és correcta. 
public class Exercici11 {
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        System.out.print("introdueix any");
        int any = text.nextInt();
        System.out.print("introdueix mes");
        int mes = text.nextInt();
        System.out.print("introdueix dia");
        int dia = text.nextInt();
    }
}
