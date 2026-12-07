package org.example.Aula11.ListaDeRevisao;

import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {

        // Exercicio 1: numeros de 1 a 20

        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }

        // Exercicio 2: contagem regressiva

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Fim!");

        Scanner sc = new Scanner(System.in);

        // Exercicio 3: tabuada

        System.out.print("Digite um numero: ");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i
                    + " = " + (numero * i));
        }

        // Exercicio 4: numeros pares

        for (int i = 1; i <= 30; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        // Exercicio 5: soma de 1 a 100

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("Soma: " + soma);

        // Exercicio 6: while

        int contador = 1;

        while (contador <= 20) {
            System.out.println(contador);
            contador++;
        }

        // Exercicio 7: do while

        int energia = 3;

        do {
            System.out.println("Jogando...");
            energia--;
        } while (energia > 0);

        // Mini desafio: triangulo de asteriscos

        System.out.print("Digite a altura: ");
        int altura = sc.nextInt();

        for (int i = 1; i <= altura; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}