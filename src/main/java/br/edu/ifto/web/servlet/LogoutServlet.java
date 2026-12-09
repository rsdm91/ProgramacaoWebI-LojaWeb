package br.edu.ifto.web.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

        // Recupera a sessão sem criar uma nova
        HttpSession session = request.getSession(false);

        // Verifica se há usuário logado, para dar o tratamento adequado
        if(session != null) {
            session.invalidate();
        }
        response.sendRedirect((request.getContextPath()+"/login"));
    }
}
