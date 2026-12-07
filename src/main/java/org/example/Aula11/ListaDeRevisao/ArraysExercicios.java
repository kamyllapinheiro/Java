package org.example.Aula11.ListaDeRevisao;

import java.util.Scanner;

public class ArraysExercicios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercicio 1

        String[] nomes = {
                "Ana", "Bruno", "Carlos", "Daniela", "Eduardo"
        };

        System.out.println("Primeiro: " + nomes[0]);
        System.out.println("Terceiro: " + nomes[2]);
        System.out.println("Ultimo: " + nomes[4]);

        // Exercicio 2

        int[] notas = {8, 6, 10, 7, 9};

        for (int nota : notas) {
            System.out.println(nota);
        }

        // Exercicio 3

        int soma = 0;

        for (int nota : notas) {
            soma += nota;
        }

        double media = (double) soma / notas.length;

        System.out.println("Soma: " + soma);
        System.out.println("Media: " + media);

        // Exercicio 4

        int[] numeros = {12, 45, 7, 30, 18};

        int maior = numeros[0];

        for (int n : numeros) {
            if (n > maior) {
                maior = n;
            }
        }

        System.out.println("Maior numero: " + maior);

        // Exercicio 5

        int[] notas2 = {8, 5, 10, 4, 7};

        int aprovadas = 0;

        for (int nota : notas2) {
            if (nota >= 7) {
                aprovadas++;
            }
        }

        System.out.println("Notas maiores ou iguais a 7: "
                + aprovadas);

        // Mini desafio: buscar nome

        System.out.print("Digite um nome: ");
        String nomeBusca = sc.nextLine();

        int posicao = -1;

        for (int i = 0; i < nomes.length; i++) {

            if (nomes[i].equalsIgnoreCase(nomeBusca)) {
                posicao = i;
                break;
            }
        }

        if (posicao == -1) {
            System.out.println("Nome nao encontrado");
        } else {
            System.out.println("Nome encontrado na posicao: "
                    + posicao);
        }
    }
}