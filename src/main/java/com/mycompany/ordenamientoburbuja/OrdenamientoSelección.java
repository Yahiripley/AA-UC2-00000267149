/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordenamientoburbuja;

/**
 *
 * @author omars
 */
public class OrdenamientoSelección {
    public static void main(String[] args) {
        int[] arreglo = {10, 4, 24, 3, 8, 12}; // 1 asignación
        int n = arreglo.length; // 1 asignación

        // Recorremos el arreglo posición por posición
        for (int i = 0; i < n - 1; i++) { // 1 init + (n) comparaciones + (n-1) incrementos
            
            // "i" es la posición que queremos llenar con el valor correcto
            int indiceMinimo = i; // 1 asignación

            // Buscamos el número más pequeño en el resto del arreglo
            for (int j = i + 1; j < n; j++) { // 1 init + (n(n+1)/2) comparaciones + (n(n-1)/2) incrementos
                if (arreglo[j] < arreglo[indiceMinimo]) { // (n(n-1)/2) comparaciones
                    // Encontramos uno más pequeño, guardamos su posición
                    indiceMinimo = j;  // 1 asignación
                }
            }

            // Intercambiamos el valor encontrado con el de la posición actual "i"
            int temp = arreglo[indiceMinimo]; // 1 asignación
            arreglo[indiceMinimo] = arreglo[i]; // 1 asignación
            arreglo[i] = temp; //1 asignación
        }

        // Imprimir el resultado final
        System.out.println("Arreglo ordenado:");
        for (int num : arreglo) {
            System.out.print(num + " ");
            
         /*--- EXPRESIÓN ALGEBRAICA (T(n))---
         El número total de comparaciones se calcula como la suma de:
         (n-1) + (n-2) + ... + 1 = n(n-1) / 2.
         Sumando las asignaciones constantes, la expresión resultante es:
         T(n) = (n^2 / 2) - (n / 2) + K (donde K son las asignaciones fijas).
         
         --- NOTACIÓN ASINTÓTICA Y JUSTIFICACIÓN---
         Notación: O(n²)
         Justificación: Incluso si el arreglo ya está ordenado, el Selection Sort 
         siempre hace la misma cantidad de comparaciones porque el bucle for interno 
         siempre recorre todo el resto del arreglo. No es un algoritmo "adaptativo", 
         por lo que su complejidad es cuadrática 
         en todos los casos (mejor, promedio y peor).
         */
        }
    }
}    
