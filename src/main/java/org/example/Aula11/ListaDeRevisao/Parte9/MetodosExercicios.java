package org.example.Aula11.ListaDeRevisao.Parte9;


import java.util.Scanner;

public class MetodosExercicios {

    // Exercicio 1

    static void mostrarBoasVindas() {
        System.out.println("Bem-vindo ao programa!");
    }

    // Exercicio 2

    static void saudacao(String nome) {
        System.out.println("Ola, " + nome + "!");
    }

    // Exercicio 3

    static int dobro(int numero) {
        return numero * 2;
    }

    // Exercicio 4

    static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    // Exercicio 5

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    // Exercicio 6

    static int somar(int a, int b) {
        return a + b;
    }

    static int somar(int a, int b, int c) {
        return a + b + c;
    }

    // Mini desafio

    static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    static void liberarEntrada(int idade) {

        if (ehMaiorDeIdade(idade)) {
            System.out.println("Pode entrar!");
        } else {
            System.out.println("Nao pode entrar!");
        }
    }

    public static void main(String[] args) {

        mostrarBoasVindas();

        saudacao("Ana");
        saudacao("Maria");
        saudacao("Julia");

        System.out.println("Dobro: " + dobro(5));

        System.out.printf("Media: %.2f%n",
                calcularMedia(8, 9));

        if (ehPar(10)) {
            System.out.println("O numero e par");
        } else {
            System.out.println("O numero e impar");
        }

        System.out.println("Soma de dois numeros: " + somar(5, 10));

        System.out.println("Soma de tres numeros: "
                + somar(5, 10, 15));

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        liberarEntrada(idade);
    }
}
