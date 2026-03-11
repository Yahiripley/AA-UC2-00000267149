/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenamientoburbuja;

/**
 *
 * @author omars
 */
public class OrdenamientoBurbuja {

   public static void main(String[] args) {
        int[] arreglo = {10, 4, 24, 3, 8, 12}; //1 asignacion
        int n = arreglo.length; //1 asignacion
        
        // Este es nuestro interruptor. 
        // Empezamos en true para que el supervisor (while) nos deje entrar la primera vez.
        boolean huboIntercambio = true; //1 asignacion

        while (huboIntercambio) { //1 condición
            // 1. Al entrar, bajamos el interruptor a false.
            // "Asumimos" que el arreglo ya está ordenado hasta que se demuestre lo contrario.
            huboIntercambio = false; //1 asignacion

            for (int j = 0; j < n - 1; j++) { // 1 init + (n) comparaciones + (n-1) incrementos
                if (arreglo[j] > arreglo[j + 1]) { // 1 comparación
                    // 2. Si entramos aquí, es porque encontramos un desorden.
                    int temp = arreglo[j]; // 1 asignacion
                    arreglo[j] = arreglo[j + 1]; // 1 asignacion
                    arreglo[j + 1] = temp; // 1 asignacion

                    // 3. Subimos el interruptor
                    // Avisamos que hubo un cambio y que el while debe repetir el ciclo.
                    huboIntercambio = true; // 1 asignacion
                }
            }
            // cada vez que pasamos, el número más grande ya llegó al final, 
            // así que en la siguiente vuelta revisamos una posición menos (n--).
            n--; // 1 asignacion + 1 resta
        }

        // Imprimir el resultado final
        System.out.println("Arreglo ordenado:");
        for (int num : arreglo) {
            System.out.print(num + " ");
            
        /*--- EXPRESIÓN ALGEBRAICA (T(n)) ---
          T(n) = (n^2 - n) / 2
          Esta expresión representa la suma de todas las comparaciones efectuadas:
          (n-1) + (n-2) + ... + 1 = n(n-1) / 2
         
          --- NOTACIÓN ASINTÓTICA Y JUSTIFICACIÓN ---
          Notación: O(n²)
          Justificación: Al analizar el crecimiento del algoritmo, ignoramos las 
          constantes y los términos de menor grado. Dado que tenemos dos bucles 
          anidados (while y for), el número de operaciones crece de forma 
          cuadrática respecto al tamaño de la entrada (n). Por tanto, el orden 
          de crecimiento es O(n²).
         */
        }
    }
}

