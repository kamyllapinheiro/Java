package org.example.Aula11.ListaDeRevisao;

import java.util.Scanner;

public class ScannerExercicios {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercicio 1

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Ola, " + nome + "!");

        // Exercicio 2

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("No proximo aniversario voce fara "
                + (idade + 1) + " anos.");

        // Exercicio 3

        System.out.print("Digite o primeiro numero: ");
        double numero1 = sc.nextDouble();

        System.out.print("Digite o segundo numero: ");
        double numero2 = sc.nextDouble();

        System.out.println("Soma: " + (numero1 + numero2));

        // Exercicio 4

        System.out.print("Digite sua altura: ");
        double altura = sc.nextDouble();

        System.out.print("Digite seu peso: ");
        double peso = sc.nextDouble();

        System.out.println("Sua altura e " + altura
                + " e seu peso e " + peso);

        // Mini desafio

        System.out.print("Digite sua idade: ");
        int idadeFicha = sc.nextInt();

        sc.nextLine();

        System.out.print("Digite seu nome: ");
        String nomeFicha = sc.nextLine();

        System.out.print("Digite sua cidade: ");
        String cidade = sc.nextLine();

        System.out.println("\n===== FICHA =====");
        System.out.println("Nome: " + nomeFicha);
        System.out.println("Idade: " + idadeFicha);
        System.out.println("Cidade: " + cidade);
    }
}