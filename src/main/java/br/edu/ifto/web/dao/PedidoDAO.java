package br.edu.ifto.web.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

public class PedidoDAO {

    private final ConnectionFactory connectionFactory;

    public PedidoDAO() {
        this.connectionFactory = new ConnectionFactory();
    }

    public int gravarPedido(Usuario usuario, List<ItemCarrinho> carrinho)
            throws SQLException {

        if (usuario == null) {
            throw new IllegalArgumentException("É necessário informar o usuário do pedido.");
        }

        if (carrinho == null || carrinho.isEmpty()) {
            throw new IllegalArgumentException("O carrinho está vazio.");
        }

        try (Connection connection = connectionFactory.getConnection()) {
            connection.setAutoCommit(false);

            try {
                int pedidoId = inserirPedido(connection, usuario.getId());
                inserirItens(connection, pedidoId, carrinho);
                atualizarTotal(connection, pedidoId);

                connection.commit();
                return pedidoId;

            } catch (SQLException | RuntimeException erro) {
                try {
                    connection.rollback();
                } catch (SQLException erroRollback) {
                    erro.addSuppressed(erroRollback);
                }
                throw erro;
            }
        }
    }

    private int inserirPedido(Connection connection, int usuarioId)
            throws SQLException {

        String sql = """
            INSERT INTO pedido (usuario_id, total)
            VALUES (?, 0)
            RETURNING id
            """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, usuarioId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("id");
                }
                throw new SQLException("O banco não retornou o ID do pedido.");
            }
        }
    }

    private void inserirItens(Connection connection, int pedidoId,
                              List<ItemCarrinho> carrinho) throws SQLException {

        String sql = """
            INSERT INTO pedido_item
                (pedido_id, produto_id, quantidade, preco_unitario)
            VALUES (?, ?, ?, ?)
            """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (ItemCarrinho item : carrinho) {
                BigDecimal precoUnitario = BigDecimal.valueOf(item.getProduto().getPreco());

                statement.setInt(1, pedidoId);
                statement.setInt(2, item.getProduto().getId());
                statement.setInt(3, item.getQtdeProdutoCarrinho());
                statement.setBigDecimal(4, precoUnitario);
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    private void atualizarTotal(Connection connection, int pedidoId)
            throws SQLException {

        String sql = """
            UPDATE pedido
            SET total = (
                SELECT SUM(quantidade * preco_unitario)
                FROM pedido_item
                WHERE pedido_id = ?
            )
            WHERE id = ?
            """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, pedidoId);
            statement.setInt(2, pedidoId);
            statement.executeUpdate();
        }
    }
}