// CLASSE OBSOLETA APÓS A IMPLEMENTAÇÃO DE PERSISTÊNCIA COM BANCO DE DADOS

package br.edu.ifto.web.dao;

import java.util.ArrayList;
import java.util.List;

import br.edu.ifto.web.model.Usuario;

public class UsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepository() {
        usuarios.add(new Usuario(1, "renan.meira@estudante.ifto.edu.br", "renan", "Renan Sales de Meira"));
        usuarios.add(new Usuario(2, "leonardo.sales@professor.ifto.edu.br", "leonardo", "Leonardo Sales"));
    }

    // Método para listar todos os usuarios
    public List<Usuario> listarUsuarios() {
        return usuarios;
    }

    // Método para buscar usuario por ID
    public Usuario buscarUsuarioID(int id) {
        for (Usuario usuario : usuarios) {
            if(usuario.getId() == id) {
                return usuario;
            }
        }
    return null;
    } 

    // Autenticar usuario
    public Usuario autenticarUsuario(String email, String senha) {
        for (Usuario usuario : usuarios) {
            // Se o e-mail for igual ao e-mail digitado no app para login
            if(usuario.getEmail().equalsIgnoreCase(email)) {
                // Testar se a senha está correta
                if(usuario.getSenha().equals(senha)) {
                    return usuario;
                }
                // Se a senha for incorreta
                else {
                    return null;
                }
            }
        }
        // Se nenhum usuário no repositório for encontrado na iteração, retornará null
        return 
        
        null;
    }

}
