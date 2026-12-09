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
    private boolean ativo;

    private int qtdeEstoque;

    public Produto(int id, String nome, String descricao, double preco, int quantidade, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.qtdeEstoque = quantidade;
        this.ativo = ativo;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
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

    public boolean isAtivo() {
        return this.ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
