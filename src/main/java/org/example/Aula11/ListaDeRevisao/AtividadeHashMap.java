package org.example.Aula11.ListaDeRevisao;


import java.util.HashMap;

public class AtividadeHashMap {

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