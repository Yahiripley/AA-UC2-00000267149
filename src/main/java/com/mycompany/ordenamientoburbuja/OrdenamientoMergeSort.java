/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordenamientoburbuja;

/**
 *
 * @author omars
 */
public class OrdenamientoMergeSort {
    public static void main(String[] args) {
        // --- 1 y 2. Conteo de Operaciones ---
        int[] arreglo = {10, 4, 24, 3, 8, 12}; // 1 asignación
        int n = arreglo.length;                // 1 asignación

        ordenarMerge(arreglo, 0, n - 1);       // Llamada inicial

        System.out.println("Arreglo ordenado:");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }

        /* --- EXPRESIÓN ALGEBRAICA (T(n)) ---
          El algoritmo divide el arreglo en dos mitades (2T(n/2)) y 
          luego las mezcla realizando 'n' comparaciones.
          La expresión resultante es: T(n) = 2T(n/2) + n.
         
          --- NOTACIÓN ASINTÓTICA Y JUSTIFICACIÓN ---
          Notación: O(n log n)
          Justificación: Debido a que el arreglo siempre se divide exactamente 
          a la mitad, se generan log(n) niveles de división. En cada nivel 
          se procesan n elementos para la mezcla. A diferencia de Quicksort, 
          Merge Sort garantiza O(n log n) incluso en el peor de los casos.
         */
    }

    public static void ordenarMerge(int[] arr, int izq, int der) {
        if (izq < der) { // 1 comparación
            int m = (izq + der) / 2; // 1 asignación

            // Llamadas recursivas para dividir
            ordenarMerge(arr, izq, m);
            ordenarMerge(arr, m + 1, der);

            // Mezclar las mitades ordenadas
            merge(arr, izq, m, der);
        }
    }

    public static void merge(int[] arr, int izq, int m, int der) {
        // Tamaños de los sub-arreglos temporales
        int n1 = m - izq + 1; // 1 asignación
        int n2 = der - m;     // 1 asignación

        int[] L = new int[n1]; // 1 asignación
        int[] R = new int[n2]; // 1 asignación

        // Copiar datos a arreglos temporales
        for (int i = 0; i < n1; ++i) L[i] = arr[izq + i]; // n1 asignaciones
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j]; // n2 asignaciones

        int i = 0, j = 0; // 2 asignaciones
        int k = izq;      // 1 asignación

        // Mezcla comparando elementos de ambos lados
        while (i < n1 && j < n2) { // Hasta n comparaciones
            if (L[i] <= R[j]) {     // 1 comparación
                arr[k] = L[i];      // 1 asignación
                i++;
            } else {
                arr[k] = R[j];      // 1 asignación
                j++;
            }
            k++;
        }

        // Copiar elementos restantes si los hay
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }
}