package br.edu.ifto.web.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//import br.edu.ifto.web.dao.ProdutoMemoriaRepository;
import java.sql.SQLException;
import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.Produto;

/**
 * Recurso: /produtos
 *
 * TODO: implemente GET /produtos.
 */
@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    // TODO: implementar o Servlet.

    // Implementa o método GET para o servlet
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //ProdutoMemoriaRepository repositorioProdutos = new ProdutoMemoriaRepository(); 

        ProdutoDAO produtoDAO = new ProdutoDAO();
        
        try {
            List<Produto> produtos = produtoDAO.listarProdutos();
            request.setAttribute("listaProdutos", produtos);

            request.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(request, response);
        }
        catch (SQLException e) {
            throw new ServletException (
                "Não foi possível consultar os produtos no banco de dados.", e
            );
        }
        

         
    }
}
