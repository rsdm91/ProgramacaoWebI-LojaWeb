package br.edu.ifto.web.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Usuario;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/confirmacao-pedido.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        List<ItemCarrinho> carrinho =
                (List<ItemCarrinho>) session.getAttribute("carrinho");

        if (carrinho == null || carrinho.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/carrinho");
            return;
        }

        PedidoDAO pedidoDAO = new PedidoDAO();
        int pedidoId;

        try {
            pedidoId = pedidoDAO.gravarPedido(usuario, carrinho);
        } catch (SQLException | RuntimeException erro) {
            log("Erro ao gravar pedido do usuário " + usuario.getId(), erro);
            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Não foi possível confirmar o pedido. Seu carrinho foi preservado."
            );
            return;
        }

        session.removeAttribute("carrinho");
        session.setAttribute("pedidoConfirmadoId", pedidoId);

        response.sendRedirect(request.getContextPath() + "/pedidos");
    }
}