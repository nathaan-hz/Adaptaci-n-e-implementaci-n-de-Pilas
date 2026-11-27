/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actpilas;

/**
 *
 * @author Nathan Hazael Merenciano Hernandez
 * PRACTICA: Adaptación e implementación de Pilas
 */
public class Pila {
    private Nodo tope;     
    private int tamanio;   

    public Pila() {
        tope = null;
        tamanio = 0;
    }
    
    public boolean estaVacia() {
        return tope == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    //Mete un numero arriba de la pila.
    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamanio++;
    }

    //Saca el numero de arriba y lo regresa.
    public int pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia, no hay nada que sacar.");
        }
        int dato = tope.getDato();
        tope = tope.getSiguiente(); // el de abajo pasa a ser el nuevo tope
        tamanio--;
        return dato;
    }

    //Regresa el numero de arriba sin sacarlo
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia, no hay cima.");
        }
        return tope.getDato();
    }
    
    //Dice si un numero esta en la pila.
    public boolean buscar(int valor) {
        Nodo aux = tope;
        while (aux != null) {   // recorremos de arriba hacia abajo
            if (aux.getDato() == valor) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    //Arma un texto con toda la pila, de arriba hacia abajo.
    public String Tostring() {
        if (estaVacia()) {
            return "[ ] (la pila esta vacia)";
        }
        String texto = "tope -> [";
        Nodo aux = tope;
        while (aux != null) {
            texto += aux.getDato();
            if (aux.getSiguiente() != null) {
                texto += ", ";
            }
            aux = aux.getSiguiente();
        }
                
        return texto + "]";
    }
}
