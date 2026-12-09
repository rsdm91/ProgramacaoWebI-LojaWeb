<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Confirmação do pedido - Loja Web</title>
    <link rel="stylesheet" href="<c:url value='/assets/css/style.css' />">
</head>
<body>

<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="<c:url value='/' />">Início</a>
            <a href="<c:url value='/produtos' />">Produtos</a>
            <a href="<c:url value='/carrinho' />">Carrinho</a>
        </nav>
    </div>
</header>

<main class="container secao">
    <section class="card">
        <c:choose>
            <c:when test="${not empty sessionScope.pedidoConfirmadoId}">
                <h2>Pedido confirmado</h2>
                <p>
                    Seu pedido nº
                    <strong><c:out value="${sessionScope.pedidoConfirmadoId}" /></strong>
                    foi registrado com sucesso.
                </p>
            </c:when>

            <c:otherwise>
                <h2>Nenhum pedido confirmado nesta sessão</h2>
                <p>Acesse o catálogo para escolher seus produtos.</p>
            </c:otherwise>
        </c:choose>

        <a class="btn btn-primario" href="<c:url value='/produtos' />">
            Continuar comprando
        </a>
    </section>
</main>

<footer>
    <div class="container">
        Programação para Web I
        <p>Aplicação iniciada em: <c:out value="${applicationScope.inicioAplicacao}" /></p>
        <p>Sessões ativas: <c:out value="${applicationScope.sessoesAtivas.get()}" /></p>
    </div>
</footer>

</body>
</html>