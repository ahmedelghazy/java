package Strings_chars;
import java.util.Scanner;
//programa que demani el dia de la setmana: dilluns, dimarts, dimecres... i que et tradueixi aquesta cadena a un enter.
public class Exercici1 {
    public static Scanner text= new Scanner(System.in); //fem una funcio.

        public static String llegirNumero(String missatge) {
           System.out.print(missatge);
           String numero = text.next().trim();/*elimina espais en blancs*/

           return numero;
    }
   public static void main(String[] args) {
    String dia = llegirNumero("inrodueix el dia de la setmana"); //l demanem el dia
   
    if ((dia.equals("Dilluns"))) { //fem el calcul i retornem el resultat
        System.out.println("Dilluns = 1");
    }else if (dia.equals("Dimarts")) {
        System.out.println("Dimarts = 2");
    }else if (dia.equals("Dimecres")) {
        System.out.println("Dimecres = 3");
    }else if (dia.equals("Dijous")) {
        System.out.println("Dijous = 4");
    }else if (dia.equals("Divendres")) {
        System.out.println("Divendres = 5");
   } else if (dia.equals("dissapte")) {
        System.out.println("Dissapte = 6");
    }else if (dia.equals("Diumenge")) {
        System.out.println("Diumenge = 7");
    }
}
}

