package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.edu.ifto.web.model.Usuario;

public class UsuarioDAO {

    private final ConnectionFactory connectionFactory;

    public UsuarioDAO() {
        this.connectionFactory = new ConnectionFactory();
    }

    public Usuario autenticarUsuario(String email, String senha) throws SQLException {
        String sql = """
            SELECT id, email, senha, nome, ativo
            FROM usuario
            WHERE LOWER(email) = LOWER(?)
              AND senha = ?
            LIMIT 1
            """;

        try (
            Connection connection = connectionFactory.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, email);
            statement.setString(2, senha);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return criarUsuario(resultSet);
                }
            }
        }

        return null;
    }

    private Usuario criarUsuario(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String email = resultSet.getString("email");
        String senha = resultSet.getString("senha");
        String nome = resultSet.getString("nome");
        boolean ativo = resultSet.getBoolean("ativo");

        return new Usuario(id, email, senha, nome, ativo);
    }
}
