package org.example.Aula11.ListaDeRevisao;

public class Operadores {

    public static void main(String[] args) {

        int a = 15;
        int b = 4;

        System.out.println("Soma: " + (a + b));
        System.out.println("Subtracao: " + (a - b));
        System.out.println("Multiplicacao: " + (a * b));
        System.out.println("Divisao: " + (a / b));
        System.out.println("Resto: " + (a % b));

        int saldo = 1000;

        saldo += 250;
        saldo -= 380;

        System.out.println("Saldo final: " + saldo);

        a = 10;
        b = 10;

        System.out.println("Igual: " + (a == b));
        System.out.println("Diferente: " + (a != b));
        System.out.println("Maior: " + (a > b));
        System.out.println("Maior ou igual: " + (a >= b));

        int idade = 20;
        boolean temCarteira = true;

        System.out.println(idade >= 18 && temCarteira);

        int numero = 15;

        System.out.println("Resto da divisao por 2: " + (numero % 2));

        int quantidade = 3;
        double precoArroz = 5.50;

        double totalCompra = quantidade * precoArroz;

        System.out.printf("Total da compra: R$ %.2f%n", totalCompra);

        // Mini desafio

        int numeroDesafio = 15;

        boolean divisivel = numeroDesafio % 3 == 0
                && numeroDesafio % 5 == 0;

        System.out.println("Divisivel por 3 e 5: " + divisivel);
    }
}