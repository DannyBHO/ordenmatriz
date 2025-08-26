package OrdenMatriz;

import java.util.Arrays;

public class OrdenacionMatriz {
    public static void main(String[] args) {
        // Matriz 3x3
        int[][] matriz = {
            {5, 8, 3},
            {1, 7, 9},
            {4, 6, 2}
        };

        int fila = 0; // fila a ordenar (0 = primera fila, 1 = segunda, 2 = tercera)

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // Ordenamos la fila seleccionada
        bubbleSort(matriz[fila]);

        System.out.println("\nMatriz despues de ordenar la fila " + fila + ":");
        imprimirMatriz(matriz);
    }

    // Método para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    // Algoritmo Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean intercambio;
        do {
            intercambio = false;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    intercambio = true;
                }
            }
        } while (intercambio);
    }
}
