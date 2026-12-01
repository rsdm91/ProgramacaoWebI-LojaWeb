package br.edu.ifto.web.model;

/**
 * TODO: modele o produto da loja.
 *
 * Requisitos mínimos sugeridos:
 * - id
 * - nome
 * - descricao
 * - preco
 */
public class Produto {
    // TODO: implementar a classe.

    private int id;
    private String nome;
    private String descricao;
    private double preco;

    private int qtdeEstoque;

    public Produto(int id, String nome, String descricao, double preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.qtdeEstoque = quantidade;
    }

    public int getId() {
        return this.id;
    }

    public void setid(int id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return this.preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return this.qtdeEstoque;
    }

    public void setQuantidade(int quantidade) {
        this.qtdeEstoque = quantidade;
    }
}
