
package org.example.Aula11.ListaDeRevisao;

import java.util.ArrayDeque;
import java.util.Deque;

public class AtividadeArrayDeque {

    public static void main(String[] args) {

        // EXERCICIO 1
        System.out.println("===== EXERCICIO 1 =====");

        Deque<String> nomes = new ArrayDeque<>();

        nomes.addFirst("Ana");
        nomes.addFirst("Bia");
        nomes.addLast("Carlos");

        System.out.println("Deque: " + nomes);


        // EXERCICIO 2
        System.out.println("\n===== EXERCICIO 2 =====");

        Deque<String> fila = new ArrayDeque<>();

        fila.addLast("Maria");
        fila.addLast("Joao");
        fila.addLast("Pedro");

        System.out.println("Primeiro: " + fila.peekFirst());
        System.out.println("Ultimo: " + fila.peekLast());

        System.out.println("Deque: " + fila);


        // EXERCICIO 3
        System.out.println("\n===== EXERCICIO 3 =====");

        System.out.println("Removido do inicio: "
                + fila.removeFirst());

        System.out.println("Removido do final: "
                + fila.removeLast());

        System.out.println("Deque depois das remocoes: " + fila);


        // EXERCICIO 4
        System.out.println("\n===== EXERCICIO 4 =====");

        Deque<String> pessoas = new ArrayDeque<>();

        pessoas.addLast("Ana");
        pessoas.addLast("Bia");
        pessoas.addLast("Carlos");

        while (!pessoas.isEmpty()) {

            System.out.println("Atendendo: " + pessoas.removeFirst());
        }

        System.out.println("Deque vazio!");


        // EXERCICIO 5
        System.out.println("\n===== EXERCICIO 5 =====");

        Deque<Integer> numeros = new ArrayDeque<>();

        numeros.addLast(10);
        numeros.addLast(20);
        numeros.addLast(30);

        System.out.println("Contem 20? " + numeros.contains(20));
        System.out.println("Contem 50? " + numeros.contains(50));


        // EXERCICIO 6
        System.out.println("\n===== EXERCICIO 6 =====");

        Deque<String> dequeVazio = new ArrayDeque<>();

        if (dequeVazio.isEmpty()) {
            System.out.println("Deque vazio!");
        } else {
            System.out.println("Primeiro: " + dequeVazio.peekFirst());
        }

        dequeVazio.addFirst("Julia");

        if (dequeVazio.isEmpty()) {
            System.out.println("Deque vazio!");
        } else {
            System.out.println("Primeiro: " + dequeVazio.peekFirst());
        }

        System.out.println("Deque final: " + dequeVazio);
    }
}