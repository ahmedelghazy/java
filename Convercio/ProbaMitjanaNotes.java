/*Programa que llegeix de teclat notes de LMSGI i PRO i calcula la mitjana */
import java.util.Scanner;
public class ProbaMitjanaNotes {
    public static void main(String[] args) {
        Scanner notes = new Scanner(System.in);
        int NotaMSGI,NotaPRO;
        System.out.println("Introdueix la nota de MSGI i de PRO");
        NotaMSGI = notes.nextInt();
        NotaPRO= notes.nextInt();
        int NumNotes = 2;
        System.out.println("Notes calculades");
        double Mitjana = (double) (NotaMSGI + NotaPRO) /NumNotes; /*posem (doblue) perque aixi la suma 
        la fa amb decimal i doni be la mitjana*/
        System.out.println("aqui tens la mitjana" + Mitjana);





        


    }
}
