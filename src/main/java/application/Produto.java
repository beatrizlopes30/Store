package application;

public abstract class Produto implements Imprimivel {
    private String nome;

    public Produto(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public abstract double calcularPreco();
}
