package br.edu.ifto.web.model;

public class Usuario {

    private int id;
    private String email;
    private String senha;
    private String nome;
    private boolean ativo;

    public Usuario(int id, String email, String senha, String nome, boolean ativo) {
        this.id = id;
        this.email = email;
        this.senha = senha;
        this.nome = nome;
        this.ativo = ativo;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return this.senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isAtivo() {
        return this.ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
