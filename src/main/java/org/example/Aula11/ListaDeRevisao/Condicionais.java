package org.example.Aula11.ListaDeRevisao;

import java.util.Scanner;

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // Exercicio 1

    System.out.print("Digite sua idade: ");
    int idade = sc.nextInt();

    if (idade >= 18) {
        System.out.println("Maior de idade");
    } else {
        System.out.println("Menor de idade");
    }

    // Exercicio 2

    System.out.print("Digite um numero: ");
    int numero = sc.nextInt();

    if (numero % 2 == 0) {
        System.out.println("Par");
    } else {
        System.out.println("Impar");
    }

    // Exercicio 3

    System.out.print("Digite o primeiro numero: ");
    int n1 = sc.nextInt();

    System.out.print("Digite o segundo numero: ");
    int n2 = sc.nextInt();

    if (n1 > n2) {
        System.out.println("Maior: " + n1);
    } else if (n2 > n1) {
        System.out.println("Maior: " + n2);
    } else {
        System.out.println("Os numeros sao iguais");
    }

    // Exercicio 4

    System.out.print("Digite sua nota: ");
    double nota = sc.nextDouble();

    if (nota >= 7) {
        System.out.println("Aprovada");
    } else if (nota >= 5) {
        System.out.println("Recuperacao");
    } else {
        System.out.println("Reprovada");
    }

    // Exercicio 5

    System.out.print("Escolha um numero de 1 a 3: ");
    int opcao = sc.nextInt();

    switch (opcao) {
        case 1:
            System.out.println("Chocolate");
            break;
        case 2:
            System.out.println("Morango");
            break;
        case 3:
            System.out.println("Baunilha");
            break;
        default:
            System.out.println("Opcao invalida");
    }

    // Exercicio 6

    System.out.print("Digite sua idade: ");
    idade = sc.nextInt();

    if (idade < 12 || idade >= 60) {
        System.out.println("Ingresso: R$ 10,00");
    } else {
        System.out.println("Ingresso: R$ 25,00");
    }

    // Mini desafio: triangulo

    System.out.print("Digite o primeiro lado: ");
    double lado1 = sc.nextDouble();

    System.out.print("Digite o segundo lado: ");
    double lado2 = sc.nextDouble();

    System.out.print("Digite o terceiro lado: ");
    double lado3 = sc.nextDouble();

    if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0
            || lado1 + lado2 <= lado3
            || lado1 + lado3 <= lado2
            || lado2 + lado3 <= lado1) {

        System.out.println("Triangulo invalido");

    } else if (lado1 == lado2 && lado2 == lado3) {

        System.out.println("Equilatero");

    } else if (lado1 == lado2
            || lado1 == lado3
            || lado2 == lado3) {

        System.out.println("Isosceles");

    } else {

        System.out.println("Escaleno");
    }
}
}