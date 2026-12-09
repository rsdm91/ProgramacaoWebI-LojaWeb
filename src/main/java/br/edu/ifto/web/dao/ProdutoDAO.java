package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.ifto.web.model.Produto;

public class ProdutoDAO {

    private final ConnectionFactory connectionFactory;

    public ProdutoDAO() {
        this.connectionFactory = new ConnectionFactory();
    }

    public List<Produto> listarProdutos() throws SQLException {
        String sql = """
            SELECT id, nome, descricao, preco, quantidade, ativo
            FROM produto
            ORDER BY id
            """;

        List<Produto> produtos = new ArrayList<>();

        try (
            Connection connection = connectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                produtos.add(criarProduto(resultSet));
            }
        }

        return produtos;
    }

    public Produto buscarProdutoId(int id) throws SQLException {
        String sql = """
            SELECT id, nome, descricao, preco, quantidade, ativo
            FROM produto
            WHERE id = ?
            """;

        try (
            Connection connection = connectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return criarProduto(resultSet);
                }
            }
        }

        return null;
    }

    private Produto criarProduto(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String nome = resultSet.getString("nome");
        String descricao = resultSet.getString("descricao");
        double preco = resultSet.getDouble("preco");
        int quantidade = resultSet.getInt("quantidade");
        boolean ativo = resultSet.getBoolean("ativo");

        return new Produto(id, nome, descricao, preco, quantidade, ativo);
    }
}
