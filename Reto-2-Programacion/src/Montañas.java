import java.util.Scanner;
import java.util.Random;

public class Montañas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        // Pedimos el tamaño de la matriz
        System.out.print("Introduce el tamaño de la matriz: ");
        int n = sc.nextInt();

        // Creamos y rellenamos la matriz con números del 0 al 9
        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = rnd.nextInt(10); // números del 0 al 9
            }
        }

        // Mostramos la matriz
        System.out.println("Matriz generada:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // Pedimos las coordenadas
        System.out.print("Introduce la fila X: ");
        int x = sc.nextInt();
        System.out.print("Introduce la columna Y: ");
        int y = sc.nextInt();

        int valor = matriz[x][y];
        System.out.println("Valor en la posición [" + x + "][" + y + "] = " + valor);

        // Contamos los vecinos y lo analizamos
        int mayores = 0;
        int menores = 0;
        int iguales = 0;
        int suma = 0;
        int totalVecinos = 0;

        // Recorremos las 8 posiciones alrededor
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {

                // Comprobamos que esté dentro de la matriz y que no sea el propio punto
                if (i >= 0 && i < n && j >= 0 && j < n && !(i == x && j == y)) {

                    totalVecinos++;
                    suma = suma + matriz[i][j];

                    if (matriz[i][j] > valor) {
                        mayores++;
                    } else if (matriz[i][j] < valor) {
                        menores++;
                    } else {
                        iguales++;
                    }
                }
            }
        }

        // Decidimos qué es
        if (mayores == 0 && totalVecinos > 0) {
            System.out.println("Es un pico.");
        }
        else if (menores == 0 && totalVecinos > 0) {
            System.out.println("Es un valle.");
        }
        else {
            // Calculamos la media redondeada
            double media = (double) suma / totalVecinos;
            int mediaRedondeada = (int) (media + 0.5);

            // Es meseta si tiene 3 o más iguales O es el valor medio redondeado
            if (iguales >= 3 || valor == mediaRedondeada) {
                System.out.println("Es una meseta.");
            } else {
                System.out.println("No es pico, ni valle, ni meseta.");
            }
        }

        sc.close();
    }
}