package org.example.Aula11.ListaDeRevisao.Parte9;


import java.util.Scanner;

public class TratamentoExcecoes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exercicio 1: divisao

        try {

            System.out.print("Digite o primeiro numero: ");
            int n1 = sc.nextInt();

            System.out.print("Digite o segundo numero: ");
            int n2 = sc.nextInt();

            System.out.println("Resultado: " + (n1 / n2));

        } catch (ArithmeticException e) {

            System.out.println("Nao e possivel dividir por zero!");

        }

        // Exercicio 2: posicao do array

        double[] notas = {8, 7, 9, 10, 6};

        try {

            System.out.print("Digite uma posicao de 0 a 4: ");
            int posicao = sc.nextInt();

            System.out.println("Nota: " + notas[posicao]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Posicao invalida!");

        }

        // Exercicio 3: idade

        try {

            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();

            System.out.println("Idade: " + idade);

        } catch (java.util.InputMismatchException e) {

            System.out.println("Digite somente numeros!");
            sc.nextLine();
        }

        // Exercicio 4: String null

        String nome = null;

        try {

            System.out.println(nome.length());

        } catch (NullPointerException e) {

            System.out.println("O nome esta vazio!");
        }

        // Exercicio 5: array invalido

        String[] nomes = {"Ana", "Maria", "Joao"};

        try {

            System.out.println(nomes[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Posicao invalida!");

        }

        System.out.println("O programa continua funcionando.");

        // Mini desafio: tres catches diferentes

        try {

            System.out.println("\n===== TESTE DE EXCECOES =====");
            System.out.println("1 - Divisao por zero");
            System.out.println("2 - Posicao invalida");
            System.out.println("3 - Erro generico");

            System.out.print("Escolha uma opcao: ");
            int opcao = sc.nextInt();

            if (opcao == 1) {

                int resultado = 10 / 0;
                System.out.println(resultado);

            } else if (opcao == 2) {

                int[] valores = {1, 2, 3};
                System.out.println(valores[5]);

            } else if (opcao == 3) {

                String texto = null;
                System.out.println(texto.length());

            } else {

                System.out.println("Opcao invalida!");
            }

        } catch (ArithmeticException e) {

            System.out.println("Erro: divisao por zero!");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Erro: posicao invalida do array!");

        } catch (Exception e) {

            System.out.println("Ocorreu um erro inesperado!");
        }
    }
}