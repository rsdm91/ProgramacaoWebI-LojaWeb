package br.edu.ifto.web.listeners;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import br.edu.ifto.web.dao.ConnectionFactory;

@WebListener
public class InicializacaoAplicacaoListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        ServletContext contexto = evento.getServletContext();

        ZoneId fuso = ZoneId.of("America/Sao_Paulo");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern(
                "dd/MM/yyyy 'às' HH:mm:ss '(GMT'X')'"
        );

        String inicioFormatado = ZonedDateTime.now(fuso).format(formato);
        contexto.setAttribute("inicioAplicacao", inicioFormatado);

        contexto.setAttribute("sessoesAtivas", new AtomicInteger(0));

        ConnectionFactory connectionFactory = new ConnectionFactory();

        try (Connection conexao = connectionFactory.getConnection()) {
            if (conexao.isValid(5)) {
                contexto.log("Conexão com o PostgreSQL validada na inicialização.");
            } else {
                contexto.log("A conexão com o PostgreSQL está inválida.");
            }
        } catch (SQLException | RuntimeException erro) {
            contexto.log("Falha ao testar a conexão com o PostgreSQL na inicialização.", erro);
        }
    }
}