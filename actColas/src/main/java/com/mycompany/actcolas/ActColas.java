/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actcolas;

import java.util.Scanner;

/**
 * PRACTICA: Adaptacion e implementacion de Colas
 * @author Nathan Hazael Merenciano Hernandez
 */
public class ActColas {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Cola c = new Cola();
        int opcion;

        do {
            System.out.println();
            System.out.println("--COLA--");
            System.out.println("1. Meter un numero al final (enqueue)");
            System.out.println("2. Sacar el del frente (dequeue)");
            System.out.println("3. Ver el frente sin sacarlo (peek)");
            System.out.println("4. Ver si la cola esta vacia");
            System.out.println("5. Ver cuantos numeros hay");
            System.out.println("6. Buscar un numero");
            System.out.println("7. Mostrar la cola");
            System.out.println("8. Prueba FIFO automatica");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1: {
                    System.out.print("Numero a meter: ");
                    int num = leer.nextInt();
                    c.enqueue(num);
                    System.out.println("Metido. Cola: " + c.toString());
                    break;
                }
                case 2: {
                    // Si esta vacia sale error y aqui lo atrapamos
                    try {
                        int sacado = c.dequeue();
                        System.out.println("Salio el " + sacado + ". Cola: " + c.toString());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 3: {
                    try {
                        System.out.println("El frente es: " + c.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }
                case 4: {
                    if (c.estaVacia()) {
                        System.out.println("Si, la cola esta vacia.");
                    } else {
                        System.out.println("No, la cola tiene numeros.");
                    }
                    break;
                }
                case 5: {
                    System.out.println("Numeros en la cola: " + c.getTamanio());
                    break;
                }
                case 6: {
                    System.out.print("Numero a buscar: ");
                    int num = leer.nextInt();
                    if (c.buscar(num)) {
                        System.out.println("Si, el " + num + " esta en la cola.");
                    } else {
                        System.out.println("El " + num + " no esta en la cola.");
                    }
                    break;
                }
                case 7: {
                    System.out.println("Cola: " + c.toString());
                    break;
                }
                case 8: {
                    // Inserta 1, 2, 3, 4, 5 y los sacamos: salen en el mismo orden
                    Cola prueba = new Cola();
                    for (int i = 1; i <= 5; i++) {
                        prueba.enqueue(i * 10);
                        System.out.println("Entra el " + (i * 10) + " -> " + prueba.toString());
                    }
                    while (!prueba.estaVacia()) {
                        System.out.println("Sale el " + prueba.dequeue() + " -> " + prueba.toString());
                    }
                    System.out.println("Salieron en el mismo orden en que entraron (FIFO).");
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
