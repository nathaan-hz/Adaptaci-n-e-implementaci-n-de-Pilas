/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actcolas;

/**
 * PRACTICA: Adaptacion e implementacion de Colas
 * @author Nathan Hazael Merenciano Hernandez
 */
public class Cola {

    private Nodo frente;  
    private Nodo fin;      
    private int tamanio;  

    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }
    
    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    //Mete un numero al final de la cola 
    public void enqueue(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            frente = nuevo;            // si es el primero, es frente y fin a la vez
        } else {
            fin.setSiguiente(nuevo);   // se forma detras del ultimo
        }
        fin = nuevo;                   // el nuevo ahora es el ultimo
        tamanio++;
    }

    //Saca el numero del frente y lo regresa 
    public int dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia, no hay nada que sacar.");
        }
        int dato = frente.getDato();
        frente = frente.getSiguiente();   // el segundo pasa a ser el frente
        if (frente == null) {
            fin = null;                   // si se vacio, el fin tambien queda en null
        }
        tamanio--;
        return dato;
    }

    //Regresa el numero del frente sin sacarlo.
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia, no hay frente.");
        }
        return frente.getDato();
    }

    //Dice si un numero esta en la cola.
    public boolean buscar(int valor) {
        Nodo aux = frente;
        while (aux != null) {   // recorremos del frente hacia el final
            if (aux.getDato() == valor) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    //Arma un texto con toda la cola, del frente al final.
    @Override
    public String toString() {
        if (estaVacia()) {
            return "[ ] (la cola esta vacia)";
        }
        String texto = "frente -> [";
        Nodo aux = frente;
        while (aux != null) {
            texto += aux.getDato();
            if (aux.getSiguiente() != null) {
                texto += ", ";
            }
            aux = aux.getSiguiente();
        }
        return texto + "] <- final";
    }
}
