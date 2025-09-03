package application;

public class Main {
    public static void main(String[] args) {
        Loja <Produto> loja = new Loja<>();

        Livro cleanCode = new Livro("CleanCode", 120.0, 5);
        Eletronico computador = new Eletronico("Computador", 1200.0, 10);
        loja.adicionarProduto(cleanCode);
        loja.adicionarProduto(computador);
        loja.listarProdutos();
    }
}