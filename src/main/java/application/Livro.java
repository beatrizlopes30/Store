package application;

public class Livro extends  Produto{
    private double valorBase;
    private double valorDesconto;

    public Livro(String nome, double valorBase, double valorDesconto) {
        super(nome);
        this.valorBase = valorBase;
        this.valorDesconto = valorDesconto;
    }
    @Override
    public double calcularPreco() {
        return valorBase * ((100-valorDesconto)/100);
    }
    @Override
    public void imprimir() {
        System.out.println("O nome do livro é: " + getNome() + " e o seu preço é " + calcularPreco());
    }
}