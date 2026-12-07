
package org.example.Aula11;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;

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

    public static class AtividadeHashMap {

        public static void main(String[] args) {

            // EXERCICIO 1
            System.out.println("===== EXERCICIO 1 =====");

            HashMap<String, Integer> pessoas = new HashMap<>();

            pessoas.put("Ana", 20);
            pessoas.put("Bia", 25);
            pessoas.put("Carlos", 30);

            System.out.println("Mapa de pessoas: " + pessoas);

            System.out.println("Idade da Ana: " + pessoas.get("Ana"));


            // EXERCICIO 2
            System.out.println("\n===== EXERCICIO 2 =====");

            HashMap<String, Double> produtos = new HashMap<>();

            produtos.put("cafe", 5.00);

            System.out.println("Produtos: " + produtos);
            System.out.println("Tamanho: " + produtos.size());

            produtos.put("cafe", 7.50);

            System.out.println("Depois de alterar o preco: " + produtos);
            System.out.println("Novo tamanho: " + produtos.size());


            // EXERCICIO 3
            System.out.println("\n===== EXERCICIO 3 =====");

            HashMap<String, String> agenda = new HashMap<>();

            agenda.put("Maria", "99999-1111");
            agenda.put("Joao", "98888-2222");

            if (agenda.containsKey("Maria")) {
                System.out.println("Telefone da Maria: "
                        + agenda.get("Maria"));
            } else {
                System.out.println("Maria nao esta na agenda.");
            }

            if (agenda.containsKey("Pedro")) {
                System.out.println("Telefone do Pedro: "
                        + agenda.get("Pedro"));
            } else {
                System.out.println("Pedro nao esta na agenda.");
            }


            // EXERCICIO 4
            System.out.println("\n===== EXERCICIO 4 =====");

            HashMap<String, Integer> estoque = new HashMap<>();

            estoque.put("Arroz", 10);
            estoque.put("Feijao", 15);

            System.out.println("Quantidade de arroz: "
                    + estoque.getOrDefault("Arroz", 0));

            System.out.println("Quantidade de macarrao: "
                    + estoque.getOrDefault("Macarrao", 0));

            System.out.println("Usando get no macarrao: "
                    + estoque.get("Macarrao"));


            // EXERCICIO 5
            System.out.println("\n===== EXERCICIO 5 =====");

            HashMap<String, Double> notas = new HashMap<>();

            notas.put("Ana", 8.5);
            notas.put("Bia", 9.0);
            notas.put("Julia", 7.5);

            System.out.println("Notas das alunas: " + notas);
            System.out.println("Quantidade de alunas: " + notas.size());

            notas.remove("Bia");

            System.out.println("Depois de remover Bia: " + notas);
            System.out.println("Novo tamanho: " + notas.size());

        }
    }
}