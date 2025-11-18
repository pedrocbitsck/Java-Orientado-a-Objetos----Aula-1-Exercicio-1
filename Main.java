package Aula1_Exercicio1;

public class Main {
    public static void main(String[] args) {
        Pessoas pessoa = new Pessoas();  // atenção no maiúsculo/minúsculo
        pessoa.nome = "Pedro";
        pessoa.idade = 16;
        pessoa.altura = 1.75;
        pessoa.apresentar();
    }
}