public class Prova2 {
    import java.util.Scanner;
//programa que llegeix el nombre del teclat i mostra el nom equivalent  
    public static void main(String[] args) {
        Scanner text = new Scanner(System.in);
        int nota;
        System.out.println("nota"); //demanem el numero 
        nota = text.nextInt(); // llegeix el numero
        if (nota < 5){ // fem un if si es meny o igual a 5
        System.out.println("Insuficient");
        }else if (nota < 6){
            System.out.println("aprovat");
        }else if (nota < 7){
            System.out.println("be");

        }
}
}
