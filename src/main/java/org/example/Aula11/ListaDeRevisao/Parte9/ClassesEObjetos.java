package org.example.Aula11.ListaDeRevisao.Parte9;
public class ClassesEObjetos {

    public static void main(String[] args) {

        // Exercicio 1 e 2: Pets

        Pet pet1 = new Pet();

        pet1.nome = "Rex";
        pet1.raca = "Labrador";
        pet1.peso = 15.5;

        Pet pet2 = new Pet();

        pet2.nome = "Mel";
        pet2.raca = "Poodle";
        pet2.peso = 8.0;

        System.out.println("===== PET 1 =====");
        System.out.println("Nome: " + pet1.nome);
        System.out.println("Raca: " + pet1.raca);
        System.out.println("Peso: " + pet1.peso);

        System.out.println("===== PET 2 =====");
        System.out.println("Nome: " + pet2.nome);
        System.out.println("Raca: " + pet2.raca);
        System.out.println("Peso: " + pet2.peso);

        // Exercicio 3: Produto

        Produto produto = new Produto();

        produto.nome = "Notebook";
        produto.preco = 2500;
        produto.quantidade = 3;

        double totalEstoque = produto.preco * produto.quantidade;

        System.out.println("\n===== PRODUTO =====");
        System.out.println("Nome: " + produto.nome);
        System.out.println("Total em estoque: R$ " + totalEstoque);

        // Exercicio 4: Aluna

        Aluna aluna = new Aluna();

        aluna.nome = "Ana";
        aluna.nota1 = 8;
        aluna.nota2 = 9;

        aluna.media = (aluna.nota1 + aluna.nota2) / 2;

        System.out.println("\n===== ALUNA =====");
        System.out.println("Nome: " + aluna.nome);
        System.out.println("Nota 1: " + aluna.nota1);
        System.out.println("Nota 2: " + aluna.nota2);
        System.out.println("Media: " + aluna.media);

        // Mini desafio: Jogadoras

        Jogadora j1 = new Jogadora();
        j1.nome = "Maria";
        j1.pontos = 100;

        Jogadora j2 = new Jogadora();
        j2.nome = "Ana";
        j2.pontos = 150;

        Jogadora j3 = new Jogadora();
        j3.nome = "Julia";
        j3.pontos = 120;

        Jogadora melhor = j1;

        if (j2.pontos > melhor.pontos) {
            melhor = j2;
        }

        if (j3.pontos > melhor.pontos) {
            melhor = j3;
        }

        System.out.println("\n===== MELHOR JOGADORA =====");
        System.out.println("Nome: " + melhor.nome);
        System.out.println("Pontos: " + melhor.pontos);
    }
}