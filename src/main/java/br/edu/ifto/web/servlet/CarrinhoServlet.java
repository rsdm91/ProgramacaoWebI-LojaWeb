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

import br.edu.ifto.web.model.ItemCarrinho;

/**
 * Recurso: /carrinho
 *
 * TODO:
 * - GET /carrinho
 * - DELETE /carrinho
 */
@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    // TODO: implementar o Servlet.

    // Implementando o método doGet()
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // Recupera a sessão
        HttpSession session = request.getSession();

        // Recupera o atributo "carrinho" da sessão, que é uma lista de itens
        // adicionados ao carrinho
        List<ItemCarrinho> itensCarrinhoList = (List<ItemCarrinho>) session.getAttribute("carrinho");

        // Verifica se o atributo da lista de itens do carrinho já existe na sessão, para dar
        // o tratamento adequado à situação de nenhuma lista existir (acesso à página "carrinho"
        // antes de adicionar qualquer produto ao carrinho).
        if(itensCarrinhoList==null) {
            itensCarrinhoList = new ArrayList<>();
            session.setAttribute("carrinho", itensCarrinhoList);
        }

        // Somando o total de itens adicionados ao carrinho e o valor total do carrinho
        // para encaminhar as informações para a .jsp apresentar na interface (página) gerada
        int qtdeTotalItens = 0;
        double valorTotalCarrinho = 0;

        for (ItemCarrinho item : itensCarrinhoList) {
            qtdeTotalItens += item.getQtdeProdutoCarrinho();
            valorTotalCarrinho += item.obterSubtotal();
        }

        
        // Fazendo as atribuições na requisição que será encaminhada à .jsp, informando
        // a quantidade total de itens calculada e o valor total do carrinho
        request.setAttribute("qtdeTotalItens", qtdeTotalItens);
        request.setAttribute("valorTotalCarrinho", valorTotalCarrinho);

        // Executa o forward para o .jsp montar a página "carrinho" de forma dinâmica
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }


    // Implementando o método doDelete()
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // Recuperação a sessão
        HttpSession session = request.getSession();

        // Recupera a lista de itens do carrinho da sessão
        List<ItemCarrinho> itensCarrinhoList = (List<ItemCarrinho>) session.getAttribute("carrinho");

        // Estrutura condicional para verificar se a lista de itens de carrinho já existe na sessão.
        // Se ainda não existe na sessão, envia resposta de erro 404.
        if(itensCarrinhoList==null) {
            response.sendError(
                HttpServletResponse.SC_NOT_FOUND, "Carrinho não encontrado na sessão."
            );
            return;
        }

        // Removendo o atributo "carrinho" da sessão
        session.removeAttribute("carrinho");

        // Informando o status de sucesso da remoção ao cliente
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}
