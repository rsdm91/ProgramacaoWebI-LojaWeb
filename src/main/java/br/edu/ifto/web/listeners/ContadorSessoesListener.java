package br.edu.ifto.web.listeners;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class ContadorSessoesListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent evento) {
        ServletContext contexto = evento.getSession().getServletContext();
        AtomicInteger sessoesAtivas =
                (AtomicInteger) contexto.getAttribute("sessoesAtivas");

        sessoesAtivas.incrementAndGet();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {
        ServletContext contexto = evento.getSession().getServletContext();
        AtomicInteger sessoesAtivas =
                (AtomicInteger) contexto.getAttribute("sessoesAtivas");

        sessoesAtivas.decrementAndGet();
    }
}