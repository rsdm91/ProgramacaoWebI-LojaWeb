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

//import br.edu.ifto.web.dao.ProdutoMemoriaRepository;
import java.sql.SQLException;
import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;

/**
 * Recurso: /carrinho/itens
 *
 * TODO:
 * - POST /carrinho/itens
 * - DELETE /carrinho/itens?id={id}
 */
@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    // TODO: implementar o Servlet.

    
    // Implementando o método doPost
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        
        // Conversão de tipo para transformar o ID enviado via método POST em número inteiro
        // e salvar na variável "id"
        int id = Integer.parseInt(request.getParameter("id"));

        // Criando uma instância do repositório de produtos
       //ProdutoMemoriaRepository repositorioProdutos = new ProdutoMemoriaRepository();

       ProdutoDAO produtoDAO = new ProdutoDAO();
       Produto produto;

        // Procurando se o produto existe no repositório de produtos
        // a partir do ID informado
        try {
            produto = produtoDAO.buscarProdutoId(id);
        }
        catch (SQLException e) {
            throw new ServletException(
                "Não foi possível consultar o produto no banco de dados.", e
            );
        }

        // Estrutura condicional para verificar se o produto não existe no repositório,
        // como resultado da busca pelo ID.
        // Se não existir, envia mensagem de erro de produto não encontrado.
        if(produto==null) {
            response.sendError(
                HttpServletResponse.SC_NOT_FOUND, "Produto não encontrado."
            );
            return;
        }

        // Recupera a sessão
        HttpSession session = request.getSession();

        // Recupera a lista de itens do carrinho da sessão
        List<ItemCarrinho> itensCarrinhoList = (List<ItemCarrinho>) session.getAttribute("carrinho");

        // Estrutura condicional para verificar se a lista de itens de carrinho já existe na sessão.
        // Se ainda não existe na sessão, cria a lista e a salva como um atributo da sessão
        // Se existir na sessão, nada será feito e as operações seguintes serão realizadas na lista
        // de itens de carrinho já recuperada da sessão
        if(itensCarrinhoList==null) {
            itensCarrinhoList = new ArrayList<>();
            session.setAttribute("carrinho", itensCarrinhoList);
        }

        // Declarando uma variável do tipo ItemCarrinho com valor "null" para verificar
        // se o item (produto) já existe no carrinho
        ItemCarrinho itemEncontrado = null;

        // Laço de repetição para executar essa tarefa de verificar
        // se o item (produto) já existe no carrinho.
        // Comparação feita a partir do atributo "id"
        for (ItemCarrinho item : itensCarrinhoList) {
            if(item.getProduto().getId() == id) {
                itemEncontrado = item;
                break;
            }
        }

        // Estrutura condicional para tratar o fluxo se o item já existia
        // ou não no carrinho.
        // Não existia: item adicionado
        // Já existia: quantidade do item aumentada no carrinho.
        if(itemEncontrado == null) {
            ItemCarrinho novoItem = new ItemCarrinho(produto, 1);
            itensCarrinhoList.add(novoItem);
        }
        else {
            itemEncontrado.incrementarQtdeProdutoCarrinho();
        }

        // Redirecionamento para o método GET para evitar novo reenvio da requisição do cliente via método POST
        response.sendRedirect(
            (request.getContextPath()+"/carrinho")
        );
    }

    // Implementando o método DELETE para deletar itens do carrinho
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // Recupera a sessão
        HttpSession session = request.getSession();

        // Recuperando o valor do "id" e realizando uma transformação para int
        int id = Integer.parseInt(request.getParameter("id"));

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

        // Declarando uma variável do tipo ItemCarrinho com valor "null" para encontrar
        // o objeto do item a ser deletado no carrinho
        ItemCarrinho itemRemover = null;

        // Laço de repetição para executar essa tarefa de encontrar o item a ser removido
        // no carrinho
        // Comparação feita a partir do atributo "id"
        for (ItemCarrinho item : itensCarrinhoList) {
            if(item.getProduto().getId() == id) {
                itemRemover = item;
                break;
            }
        }

        // Estrutura condicional para tratar o fluxo se o item já existia
        // ou não no carrinho.
        // Não existia: envia resposta HTTP de erro 404.
        // Já existia: item excluído do carrinho.
        if(itemRemover == null) {
            response.sendError(
                HttpServletResponse.SC_NOT_FOUND, "Item a ser removido não encontrado no carrinho."
            );
            return;
        }
        else {
            itensCarrinhoList.remove(itemRemover);
        }
        
        // Informa ao cliente o status de sucesso na requisição pelo método DELETE
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}