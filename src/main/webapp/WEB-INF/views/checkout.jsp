<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<fmt:setLocale value="pt_BR" />

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Finalizar Pedido - Loja Web</title>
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
            <c:if test="${!empty sessionScope.usuarioLogado}">
                <a href="<c:url value='/logout' />">Sair</a>
            </c:if>
        </nav>
    </div>

    <c:if test="${!empty sessionScope.usuarioLogado}">
    <div class="nome usuario">
        Olá, <strong><c:out value="${sessionScope.usuarioLogado.nome}" /></strong>.
    </div>
</c:if>

</header>

<main class="container secao">
    <h2>Finalizar pedido</h2>
    <p>Confira os dados antes de confirmar a compra.</p>

    <section class="card">
        <h3>Cliente</h3>
        <p>
            <strong>Nome:</strong>
            <c:out value="${sessionScope.usuarioLogado.nome}" />
        </p>
        <p>
            <strong>E-mail:</strong>
            <c:out value="${sessionScope.usuarioLogado.email}" />
        </p>
    </section>

    <section class="card">
        <h3>Itens do pedido</h3>

        <table class="tabela-checkout">
            <thead>
                <tr>
                    <th scope="col">Produto</th>
                    <th scope="col">Quantidade</th>
                    <th scope="col">Preço unitário</th>
                    <th scope="col">Subtotal</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${sessionScope.carrinho}" var="item">
                    <tr>
                        <td><c:out value="${item.produto.nome}" /></td>
                        <td><c:out value="${item.qtdeProdutoCarrinho}" /></td>
                        <td>
                            <fmt:formatNumber value="${item.produto.preco}"
                                              type="currency"
                                              currencyCode="BRL" />
                        </td>
                        <td>
                            <fmt:formatNumber value="${item.obterSubtotal()}"
                                              type="currency"
                                              currencyCode="BRL" />
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <p>
            <strong>Total do pedido:</strong>
            <fmt:formatNumber value="${requestScope.valorTotalCarrinho}"
                              type="currency"
                              currencyCode="BRL" />
        </p>
    </section>

    <form action="<c:url value='/pedidos' />" method="post">
        <button class="btn btn-primario" type="submit">
            Confirmar pedido
        </button>
    </form>

    <p>
        <a href="<c:url value='/carrinho' />">Voltar ao carrinho</a>
    </p>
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