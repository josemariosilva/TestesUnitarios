package org.example;

public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int i) {
        this.nome = nome;
        this.idade = i;
    }


    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public static boolean isNotNameInvalido(String texto) {
        return texto == null || texto.isBlank();
    }

    public static boolean isIdadeInvalida(Integer idade) {
        return (idade == null || idade <= 0);
    }

    // Método  para validar se a pessoa é maior de idade
    public boolean isMaiorDeIdade() {
        return idade >= 18;
    }

}
