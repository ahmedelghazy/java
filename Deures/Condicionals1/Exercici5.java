package Deures.Condicionals1;
//programa que demani 3 números i els mostri ordenats de major a menor.
import java.util.Scanner;

public class Exercici5 {
   public static void main(String[] args) {
    Scanner text = new Scanner(System.in);
    System.out.println("introdueix tres numeros");
    
    int numero1 = text.nextInt();
    int numero2 = text.nextInt();
    int numero3 = text.nextInt();

    if (numero1 >= numero2 && numero1 >= numero3) { // si numero un es major que dos y que tres
      if (numero2 >= numero3) { // si numero 2 es major o igual a tres
         System.out.println("ordenats" + numero1 + numero2 + numero3);
      }
    } else if (numero2 >= numero1 && numero2 >= numero3) { // si numero dos es major de un i que trres
      if (numero1 >= numero3) { //si numero un es major o igual a 3
         System.out.println("ordenats" + numero2 + numero1 + numero3);
      }
    } else if (numero3 >= numero1 && numero3 >= numero2) { // si numero tres es major que tots tres
            if (numero1 >= numero2) { // i numero un major a
               System.out.println("ordenats" + numero3 + numero1 + numero2);
            }
    }
      
    
    
   } 
}
