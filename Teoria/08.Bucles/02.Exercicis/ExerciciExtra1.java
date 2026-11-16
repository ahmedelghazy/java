public class ExerciciExtra1 {
    public static void main(String[] args) {
        //llegir una frase del tecla i motrar un caracter de la frase en cada linia
        Utils.borrarPantalla();

        //llegir frase del teclat
        String frase = Utils.llegirfraseString("frase:  ");

        System.out.println(frase.length());

        for(int i = 0; i < frase.length(); i++) {
            System.out.println(frase.charAt(i));
        }
    }
}
