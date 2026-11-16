public class ExerciciExtra2 {
 public static void main(String[] args) {
            //llegir una frase del tecla i motrar un caracter de la frase en cada linia decrementat
        Utils.borrarPantalla();

        //llegir frase del teclat
        String frase = Utils.llegirString("frase:  ");

        System.out.println(frase.length());
    //comensa amb el length
       for (int i = frase.length(); i > 0; i--) {
        System.out.println(frase.charAt(i));
}
}
}
