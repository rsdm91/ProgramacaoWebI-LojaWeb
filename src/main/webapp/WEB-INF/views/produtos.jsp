<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:setLocale value="pt_BR"/>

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
    <title>Produtos - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div><h1>Loja Web</h1></div>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a class="ativo" href="produtos">Produtos</a>
            <a href="carrinho">Carrinho <span class="contador">${qtdeTotalItens}</span></a>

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

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Produtos</h2>
            <p>Os dados abaixo são dinâmicos.</p>
        </div>
    </div>

    <div class="grade-produtos">
        <c:forEach items="${listaProdutos}" var="produto">
            <article class="produto-card">
                <h3>${produto.nome}</h3>
                <p class="produto-descricao">${produto.descricao}.</p>
                <strong class="preco">
                    <fmt:formatNumber value="${produto.preco}"
                      type="currency"
                      currencyCode="BRL" />
                </strong>
                <form action="carrinho/itens" method="post">
                    <input type="hidden" name="id" value="${produto.id}">
                    <button class="btn btn-primario btn-bloco" type="submit">Adicionar ao carrinho</button>
                </form>
            </article>
        </c:forEach>
    </div>
</main>

<footer><div class="container">Programação para Web I
    <p>Aplicação iniciada em: <c:out value="${applicationScope.inicioAplicacao}" /></p>
    <p>Sessões ativas: <c:out value="${applicationScope.sessoesAtivas.get()}" /></p>
</div></footer>
</body>
</html>
