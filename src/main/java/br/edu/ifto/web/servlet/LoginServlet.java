package br.edu.ifto.web.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
//import br.edu.ifto.web.dao.UsuarioRepository;
import java.sql.SQLException;
import br.edu.ifto.web.dao.UsuarioDAO;

import br.edu.ifto.web.model.Usuario;

/**
 * Recurso: /login
 *
 * TODO:
 * - GET /login
 * - POST /login
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    // TODO: implementar o Servlet.

    // Implementando o método doGet()
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // Recupera a sessão
        HttpSession session = request.getSession();

        // Recupera o atributo "usuario" da sessão, que é do tipo Usuario, e salva na variável "usuarioLogado"
        Usuario usuarioLogado = (Usuario)session.getAttribute("usuario");

        // Verifica se há usuário logado, para dar o tratamento adequado
        //if(usuarioLogado!=null) {
            //request.getRequestDispatcher("/WEB-INF/index.jsp").forward(request, response);
        //    response.sendRedirect(
        //        (request.getContextPath()+"/")
        //    );
        //    return;
        //}

        // Executa o forward para o .jsp montar a página "login" de forma dinâmica
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }


    // Implementando o método doPost()
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // Recuperação a sessão
        HttpSession session = request.getSession();

        // Recupera o atributo "usuario" da sessão, que é do tipo String, e salva na variável "usuarioLogado"
        Usuario usuarioLogado = (Usuario)session.getAttribute("usuario");

        // Recupera atributos inseridos na requisição pelo método post
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        // Criando uma instância do repositório de usuários
        //UsuarioRepository usuarioRepositorio = new UsuarioRepository();

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        //List<Usuario> usuarioLista = usuarioRepositorio.listarUsuarios();

        try {
            usuarioLogado = usuarioDAO.autenticarUsuario(email, senha);
        }
        catch (SQLException e) {
            throw new ServletException(
                "Não foi possível autenticar o usuário.", e
            );
        }
        
        // Estrutura condicional para verificar a autenticação do usuário falhou ou não
        if(usuarioLogado==null) {
            boolean erroLogin = true;
            //boolean loginSucesso = true;
            //request.setAttribute("loginSucesso", loginSucesso);
            request.setAttribute("erroLogin", erroLogin);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
        else {
            // Redirecionamento para o método GET para evitar novo reenvio da requisição do cliente via método POST
            //boolean loginSucesso = true;
            //session.setAttribute("loginSucesso", loginSucesso);
            session.setAttribute("usuarioLogado", usuarioLogado);
            response.sendRedirect(
                (request.getContextPath())
            );
        }
    }
}
