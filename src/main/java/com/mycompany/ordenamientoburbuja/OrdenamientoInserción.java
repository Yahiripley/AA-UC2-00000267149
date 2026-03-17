/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordenamientoburbuja;

/**
 *
 * @author omars
 */
public class OrdenamientoInserción {
    public static void main(String[] args) {     
        int[] arreglo = {10, 4, 24, 3, 8, 12}; // 1 asignación
        int n = arreglo.length;                // 1 asignación

        // El bucle comienza desde el segundo elemento (índice 1)
        for (int i = 1; i < n; i++) {          // 1 init + (n) comparaciones + (n-1) incrementos
            int valorActual = arreglo[i];      // 1 asignación
            int j = i - 1;                     // 1 asignación

            // Movemos los elementos que son mayores al valorActual a una posición adelante
            while (j >= 0 && arreglo[j] > valorActual) { // Hasta (i) comparaciones por vuelta
                arreglo[j + 1] = arreglo[j];   // 1 asignación
                j--;                           // 1 resta + 1 asignación
            }
            // Insertamos el valorActual en su posición correcta
            arreglo[j + 1] = valorActual;      // 1 asignación
        }

        // Imprimir el resultado final
        System.out.println("Arreglo ordenado:");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }

        /*--- EXPRESIÓN ALGEBRAICA (T(n)) ---
         * En el peor de los casos (arreglo invertido), el bucle while realiza 
         * 1 + 2 + 3 + ... + (n-1) comparaciones.
         * La fórmula resultante es: T(n) = (n^2 + n) / 2 + constantes.
         *
         * --- NOTACIÓN ASINTÓTICA Y JUSTIFICACIÓN ---
         * Notación: O(n²)
         * Justificación: Al ser un algoritmo con dos bucles anidados, el número 
         * de operaciones aumenta de forma cuadrática respecto al tamaño del 
         * arreglo. Aunque es muy eficiente para arreglos casi ordenados (O(n)), 
         * su complejidad en el peor caso es definida por el término dominante n².
         */
    }
}