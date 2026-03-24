/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordenamientoburbuja;

/**
 *
 * @author omars
 */
public class OrdenamientoQuickSort {
    public static void main(String[] args) {
        int[] arreglo = {10, 4, 24, 3, 8, 12}; // 1 asignación
        int n = arreglo.length;                // 1 asignación

        System.out.println("Arreglo original:");
        imprimirArreglo(arreglo);

        quicksort(arreglo, 0, n - 1);

        System.out.println("\nArreglo ordenado:");
        imprimirArreglo(arreglo);

        /*--- EXPRESIÓN ALGEBRAICA (T(n)) ---
         * En Quicksort, la complejidad depende de la división del arreglo.
         * En el caso promedio, el arreglo se divide a la mitad en cada paso:
         * T(n) = 2T(n/2) + n. 
         * Esto suma un esfuerzo aproximado de: T(n) = n * log2(n).
         *
         * --- NOTACIÓN ASINTÓTICA Y JUSTIFICACIÓN ---
         * Notación: O(n log n)
         * Justificación: Quicksort divide el problema en sub-problemas más pequeños 
         * de forma logarítmica (log n niveles). En cada nivel se comparan n elementos. 
         * Aunque en el peor caso puede ser O(n²), su comportamiento estándar y 
         * más eficiente es O(n log n).
         */
    }

    public static void quicksort(int[] arr, int bajo, int alto) {
        if (bajo < alto) { // 1 comparación
            // Partición: coloca el pivote en su lugar
            int indicePivote = particion(arr, bajo, alto); // 1 asignación + llamada

            // Llamadas recursivas para ordenar las dos mitades
            quicksort(arr, bajo, indicePivote - 1); 
            quicksort(arr, indicePivote + 1, alto);
        }
    }

    public static int particion(int[] arr, int bajo, int alto) {
        int pivote = arr[alto]; // Elegimos el último como pivote (1 asig.)
        int i = (bajo - 1);     // Índice del elemento más pequeño (1 asig.)

        for (int j = bajo; j < alto; j++) { // init + comp + inc
            if (arr[j] <= pivote) {         // 1 comparación
                i++;                        // 1 incremento
                // Intercambio
                int temp = arr[i];          // 1 asignación
                arr[i] = arr[j];            // 1 asignación
                arr[j] = temp;              // 1 asignación
            }
        }
        // Colocar el pivote en su lugar final
        int temp = arr[i + 1];              // 1 asignación
        arr[i + 1] = arr[alto];             // 1 asignación
        arr[alto] = temp;                   // 1 asignación
        
        return i + 1;                       // 1 retorno
    }

    public static void imprimirArreglo(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}