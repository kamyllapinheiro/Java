package org.example.Aula11.ListaDeRevisao;


public class VariaveisETipos {

    public static void main(String[] args) {

        String nome = "Maria";
        int idade = 20;
        double altura = 1.65;
        boolean jaProgramou = true;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Ja programou antes: " + jaProgramou);

        String cidade = "Salvador";
        System.out.println("Eu moro em " + cidade + ".");

        String primeiroNome = "Maria";
        String sobrenome = "Silva";

        System.out.println(primeiroNome + " " + sobrenome);

        double preco = 29.90;
        System.out.println("O preco e R$ " + preco);

        boolean temCarteira = true;
        System.out.println("Tem carteira: " + temCarteira);

        // Mini desafio: trocar valores

        int a = 10;
        int b = 20;

        int auxiliar = a;
        a = b;
        b = auxiliar;

        System.out.println("Valor de a: " + a);
        System.out.println("Valor de b: " + b);
    }
}