import java.util.Scanner;

public class Kaprekar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Leemos números hasta que el usuario introduzca un 0
        while (true) {
            System.out.println("Introduce un numero: ");
            int numero = sc.nextInt();
            if (numero == 0) break;

            System.out.println(esKaprekar(numero) ? "SI" : "NO");
        }
    }

    // Comprueba si un número es de Kaprekar
    public static boolean esKaprekar(int numero) {
        if (numero < 1) return false;

        // Cuadrado del número
        long sq = (long) numero * numero;
        long potencia = 10;

        // Probamos todas las formas de dividir el cuadrado en dos partes
        while (potencia <= sq * 10) {
            // Parte derecha
            long right = sq % potencia;
            // Parte izquierda
            long left  = sq / potencia;

            // Si la parte derecha no es 0 y suman el número original → es Kaprekar
            if (right != 0 && left + right == numero) {
                return true;
            }
            potencia *= 10;
        }
        return false;
    }
}