package br.edu.ifto.web.filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AutenticacaoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest requisicao = (HttpServletRequest) request;
        HttpServletResponse resposta = (HttpServletResponse) response;

        HttpSession sessao = requisicao.getSession(false);

        if (sessao == null || sessao.getAttribute("usuarioLogado") == null) {
            resposta.sendRedirect(requisicao.getContextPath() + "/login");
            return;
        }

        chain.doFilter(request, response);
    }
}