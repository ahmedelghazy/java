import java.util.Scanner;
//programa que demani dia, mes i any, i digui si la data és correcta. 
public class Exercici11 {
   
    public static Scanner text = new Scanner(System.in); //fem una funcio
    public static int llegirNumero(String misstage){
        System.out.print(misstage);
        int numero = text.nextInt();
        return numero;

    }
    public static void main(String[] args) {
        
        int any = llegirNumero("introdueix el any"); //introdueix les dades
        int mes = llegirNumero("introdueix el mes");
        int dia = llegirNumero("introdueix el dia");

        if (any < 1965) { //mirem que el any sigui correcte
            System.out.println("any no valida");
        }

        if (mes < 1 || mes > 12) { // que el mes tambe sigui correcte
            System.out.println("mes incorrecte");
        }
        
        if (mes == 4 || mes == 6 || mes == 9 || mes == 10) { //fem que els mesos amb 30 dies no tinguin 31
            System.out.println("aquestos mesos tenen nomes 30 dies");
            dia = 30;
        }

        if (mes == 2){ // fem que febrer tingui 28 dies
            dia = 28;
            //any transpaç i  si es transpas
            if (any % 4 == 0 && any % 100 != 0) {
                System.out.println("Es un any transpas");
                dia = 29;
            }
        }
        else{
            System.out.println("la data es correcta");
        }
}
}
