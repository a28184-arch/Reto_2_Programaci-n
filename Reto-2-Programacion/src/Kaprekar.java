import java.util.Scanner;

public class Kaprekar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Introduce un numero: ");
            int numero = sc.nextInt();
            if (numero == 0) break;

            System.out.println(esKaprekar(numero) ? "SI" : "NO");
        }
    }

    public static boolean esKaprekar(int numero) {
        if (numero < 1) return false;

        long sq = (long) numero * numero;
        long potencia = 10;

        while (potencia <= sq * 10) {
            long right = sq % potencia;
            long left  = sq / potencia;

            if (right != 0 && left + right == numero) {
                return true;
            }
            potencia *= 10;
        }
        return false;
    }
}
