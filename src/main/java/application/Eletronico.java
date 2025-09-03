package application;

public class Eletronico extends  Produto{
    private double valorBase;
    private double taxa;

    public Eletronico(String nome, double valorBase, double taxa) {
        super(nome);
        this.valorBase = valorBase;
        this.taxa = taxa;
    }

    @Override
    public double calcularPreco() {
        return valorBase + ((valorBase*taxa)/100);
    }
    @Override
    public void imprimir() {
        System.out.println("O nome do eletronico é: " + getNome() + " e o seu preço é " + calcularPreco());
    }
}