//Donat un nombre enter positiu i un dígit, calcula quantes vegades el dígit apareix dins del nombre.
public class Exercici9 {
    public static void main(String[] args) {
    int nombres = Utils.llegirEnter("introdueix un nombre");
    int digit = Utils.llegirEnter("tambe un digit");
    int vegades = nombres - digit;
    for(int i = nombres; i == digit; i++){
        vegades++;
    }
    System.out.println(vegades);
    }
}
