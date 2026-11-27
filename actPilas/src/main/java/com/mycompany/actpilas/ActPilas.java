/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.actpilas;
import java.util.Scanner;

/**
 *
 * @author Nathan Hazael Merenciano Hernandez
 * PRACTICA: Adaptación e implementación de Pilas
 */
public class ActPilas {

public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Pila p = new Pila();
        int opcion;

        do {
            System.out.println();
            System.out.println("--PILA--");
            System.out.println("1. Meter un numero (push)");
            System.out.println("2. Sacar el de arriba (pop)");
            System.out.println("3. Ver la cima sin sacarla (peek)");
            System.out.println("4. Ver si la pila esta vacia");
            System.out.println("5. Ver cuantos numeros hay");
            System.out.println("6. Buscar un numero");
            System.out.println("7. Mostrar la pila");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1: {
                    System.out.print("Numero a meter: ");
                    int num = leer.nextInt();
                    p.push(num);
                    System.out.println("Metido. Pila: " + p.Tostring());
                    break;
                }
                case 2: {
                    // Si esta vacia sale error y aqui lo atrapamos
                    try {
                        int sacado = p.pop();
                        System.out.println("Salio el " + sacado + ". Pila: " + p.Tostring());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 3: {
                    try {
                        System.out.println("La cima es: " + p.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 4: {
                    if (p.estaVacia()) {
                        System.out.println("Si, la pila esta vacia.");
                    } else {
                        System.out.println("No, la pila tiene numeros.");
                    }
                    break;
                }
                case 5: {
                    System.out.println("Numeros en la pila: " + p.getTamanio());
                    break;
                }
                case 6: {
                    System.out.print("Numero a buscar: ");
                    int num = leer.nextInt();
                    if (p.buscar(num)) {
                        System.out.println("Si, el " + num + " esta en la pila.");
                    } else {
                        System.out.println("El " + num + " no esta en la pila.");
                    }
                    break;
                }
                case 7: {
                    System.out.println("Pila: " + p.Tostring());
                    break;
                }
                case 0: {
                    System.out.println("Adios.");
                    break;
                }
                default: {
                    System.out.println("Opcion no valida.");
                }
            }
        } while (opcion != 0);
    }
}
