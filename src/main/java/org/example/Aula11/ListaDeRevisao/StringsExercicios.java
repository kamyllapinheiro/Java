package org.example.Aula11.ListaDeRevisao;

import java.util.Scanner;

public class StringsExercicios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercicio 1

        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = sc.nextLine();

        System.out.println("Quantidade de letras: "
                + nomeCompleto.replace(" ", "").length());

        // Exercicio 2

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Maiusculo: " + nome.toUpperCase());
        System.out.println("Minusculo: " + nome.toLowerCase());

        // Exercicio 3

        System.out.println("Primeira letra: " + nome.charAt(0));

        // Exercicio 4

        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();

        if (frase.contains(palavra)) {
            System.out.println("A palavra aparece na frase");
        } else {
            System.out.println("A palavra nao aparece na frase");
        }

        // Exercicio 5

        System.out.print("Digite um nome: ");
        String nome1 = sc.nextLine();

        System.out.print("Digite novamente: ");
        String nome2 = sc.nextLine();

        if (nome1.equalsIgnoreCase(nome2)) {
            System.out.println("Os nomes sao iguais");
        } else {
            System.out.println("Os nomes sao diferentes");
        }

        // Exercicio 6

        System.out.print("Digite um nome: ");
        String nome3 = sc.nextLine();

        System.out.println(nome3.trim().toUpperCase());

        // Mini desafio

        System.out.print("Digite uma palavra: ");
        String palavraDesafio = sc.nextLine();

        palavraDesafio = palavraDesafio.trim().toLowerCase();

        if (!palavraDesafio.isEmpty()
                && palavraDesafio.charAt(0)
                == palavraDesafio.charAt(palavraDesafio.length() - 1)) {

            System.out.println("Sim, comeca e termina com a mesma letra");

        } else {
            System.out.println("Nao, as letras sao diferentes");
        }
    }
}