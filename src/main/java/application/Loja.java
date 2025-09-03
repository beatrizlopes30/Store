package application;

import java.util.*;

public class Loja <T extends Produto & Imprimivel> {
    private Set<T> produtosArmazenados = new HashSet<>();

    public void adicionarProduto (T produto){
        produtosArmazenados.add(produto);
    }

    public void listarProdutos(){
        for (T produto : produtosArmazenados){
            produto.imprimir();
        }

    }
}
