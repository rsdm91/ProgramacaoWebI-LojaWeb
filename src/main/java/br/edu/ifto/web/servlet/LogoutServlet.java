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
import br.edu.ifto.web.dao.UsuarioRepository;

import br.edu.ifto.web.model.Usuario;

/**
 * Recurso: /logout
 *
 * TODO:
 * - GET /logout
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    // Implementando o método doGet()
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // Recupera a sessão
        HttpSession session = request.getSession();

        // Recupera o atributo "usuario" da sessão, que é do tipo Usuario, e salva na variável "usuarioLogado"
        Usuario usuarioLogado = (Usuario)session.getAttribute("usuario");

        // Verifica se há usuário logado, para dar o tratamento adequado
        if(usuarioLogado==null) {
            session.invalidate();
            //response.sendRedirect(
            //    (request.getContextPath())
            //);
            //request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            response.sendRedirect(
                (request.getContextPath()+"/login")
            );
        }
    }
}
