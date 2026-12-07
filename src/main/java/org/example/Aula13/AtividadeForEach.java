package org.example.Aula13;

import java.util.ArrayList;

public class AtividadeForEach {

    public static void main(String[] args) {

        // EXERCICIO 1
        System.out.println("===== EXERCICIO 1 =====");

        String[] nomes = {"Ana", "Maria", "Joao", "Pedro"};

        for (String nome : nomes) {
            System.out.println(nome);
        }


        // EXERCICIO 2
        System.out.println("\n===== EXERCICIO 2 =====");

        ArrayList<Double> notasLista = new ArrayList<>();

        notasLista.add(8.0);
        notasLista.add(7.5);
        notasLista.add(9.0);
        notasLista.add(6.5);
        notasLista.add(10.0);

        for (double nota : notasLista) {
            System.out.println(nota);
        }


        // EXERCICIO 3
        System.out.println("\n===== EXERCICIO 3 =====");

        int[] notas = {8, 6, 10, 7};

        int soma = 0;

        for (int nota : notas) {
            soma += nota;
        }

        double media = (double) soma / notas.length;

        System.out.println("Soma das notas: " + soma);
        System.out.println("Media das notas: " + media);


        // EXERCICIO 4
        System.out.println("\n===== EXERCICIO 4 =====");

        String[] nomes2 = {
                "Ana", "Mariana", "Joao", "Beatriz", "Carlos"
        };

        int quantidade = 0;

        for (String nome : nomes2) {

            if (nome.length() > 5) {
                quantidade++;
            }
        }

        System.out.println("Quantidade de nomes com mais de 5 letras: "
                + quantidade);


        // EXERCICIO 5
        System.out.println("\n===== EXERCICIO 5 =====");

        System.out.println("Usando for normal:");

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }

        System.out.println("\nUsando for-each:");

        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}