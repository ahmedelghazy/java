import java.util.Scanner;
//Escriu un programa que demani una nota numèrica entera i digui a quin rang de nota es troba. 
public class Prova1 {
    public static void main(String[] args) {
        System.out.println("programa que diu si estas aprobat a suspes"); 
        Scanner text = new Scanner(System.in);
        int nota;
        System.out.println("Posa el numero"); //demanem el numero 
        nota = text.nextInt(); // llegeix el numero
        if (nota < 5){ // fem un if si es meny o igual a 5
        System.out.println("Insuficient");
        }else{
            if (nota < 6) { // nota >= i <6
                System.out.println("suficient");
            }else{
                if (nota < 7) {
                    System.out.println("be");
                }else{
                    if (nota < 9) {
                        System.out.println("notable");
                    }else{
                        if (nota > 9) {
                            System.out.println("exel·lent");
                        }
                    }
                }
            }
            
            
        }

        
}
}