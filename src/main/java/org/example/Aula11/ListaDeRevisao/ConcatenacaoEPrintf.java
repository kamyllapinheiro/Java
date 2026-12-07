package org.example.Aula11.ListaDeRevisao;


public class ConcatenacaoEPrintf {

    public static void main(String[] args) {

        String nome = "Ana";
        int idade = 28;

        System.out.println(nome + " tem " + idade + " anos.");

        double nota1 = 8.0;
        double nota2 = 7.0;

        double media = (nota1 + nota2) / 2;

        System.out.printf("Media: %.2f%n", media);

        double preco = 49.90;

        System.out.printf("Preco: R$ %.2f%n", preco);

        double altura = 1.70;

        System.out.printf(
                "Nome: %s | Idade: %d | Altura: %.2f%n",
                nome, idade, altura
        );

        // Mini desafio: recibo

        String produto1 = "Arroz";
        String produto2 = "Feijao";
        String produto3 = "Macarrao";

        double valor1 = 25.50;
        double valor2 = 8.90;
        double valor3 = 6.50;

        double total = 0;

        System.out.println("\n===== RECIBO =====");

        total += valor1;
        System.out.printf("%s - R$ %.2f%n", produto1, valor1);

        total += valor2;
        System.out.printf("%s - R$ %.2f%n", produto2, valor2);

        total += valor3;
        System.out.printf("%s - R$ %.2f%n", produto3, valor3);

        System.out.printf("TOTAL: R$ %.2f%n", total);
    }
}