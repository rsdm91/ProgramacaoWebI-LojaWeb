<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:forEach items="${sessionScope.carrinho}" var="item">
    <c:set
        var="qtdeTotalItens"
        value="${qtdeTotalItens + item.qtdeProdutoCarrinho}" />
</c:forEach>


<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>
        <nav class="menu">
            <a class="ativo" href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a href="carrinho">Carrinho<span class="contador">${qtdeTotalItens}</span></a>
            
            
            <c:if test="${empty sessionScope.usuarioLogado}">
                <a href="login">Entrar</a>
            </c:if>
            <c:if test="${!empty sessionScope.usuarioLogado}">
                <a href="logout">Sair</a>
            </c:if>
        </nav>
    </div>

    <c:if test="${!empty sessionScope.usuarioLogado}">
            <div class="nome usuario">
                Olá, <strong>${sessionScope.usuarioLogado.nome}</strong>.
            </div>
    </c:if>
</header>

<main>
    <section class="hero">
        <div class="container">
            <span class="badge">Projeto Java Web</span>
            <h2>Sua loja de equipamentos de informática</h2>
            <p>Projeto didático para praticar HTTP, Servlets, HttpSession, JSP, EL/JSTL e organização de endpoints.</p>
            <div class="hero-acoes">
                <a class="btn btn-primario" href="produtos">Ver produtos</a>
                <a class="btn btn-secundario" href="carrinho">Meu carrinho</a>
                <a class="btn btn-primario" href="login">Login</a>
            </div>
        </div>
    </section>

    <section class="container secao">
        <h2>Conheça a aplicação</h2>
        <div class="cards">
            <article class="card">
                <h3>Produtos</h3>
                <p>Consulte os equipamentos disponíveis na loja.</p>
                <a href="produtos">Ver produtos →</a>
            </article>
            <article class="card">
                <h3>Carrinho</h3>
                <p>Adicione produtos e mantenha suas escolhas durante a sessão.</p>
                <a href="carrinho">Ver carrinho →</a>
            </article>
            <article class="card">
                <h3>Java Web</h3>
                <p>Implemente a comunicação entre navegador, Servlet, sessão e JSP.</p>
            </article>
        </div>
    </section>
</main>

<footer>
    <div class="container">
        <p>Programação para Web I</p>
        <p>Aplicação iniciada em: <c:out value="${applicationScope.inicioAplicacao}" /></p>
        <p>Sessões ativas: <c:out value="${applicationScope.sessoesAtivas.get()}" /></p>
    </div>
</footer>
</body>
</html>