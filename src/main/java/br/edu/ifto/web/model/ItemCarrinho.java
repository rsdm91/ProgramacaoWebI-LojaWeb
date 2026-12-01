package br.edu.ifto.web.model;

/**
 * TODO: represente um produto e sua quantidade no carrinho.
 */
public class ItemCarrinho {
    // TODO: implementar a classe.

    private Produto produto;
    private int qtdeProdutoCarrinho;

    public ItemCarrinho(Produto produto, int qtdeProdutoCarrinho) {
        this.produto = produto;
        this.qtdeProdutoCarrinho = qtdeProdutoCarrinho;
    }

    public Produto getProduto() {
        return this.produto;
    }

    public int getQtdeProdutoCarrinho() {
        return this.qtdeProdutoCarrinho;
    }

    public void incrementarQtdeProdutoCarrinho() {
        this.qtdeProdutoCarrinho += 1;
    }

    public double obterSubtotal() {
        return produto.getPreco() * this.qtdeProdutoCarrinho;
    }
}
