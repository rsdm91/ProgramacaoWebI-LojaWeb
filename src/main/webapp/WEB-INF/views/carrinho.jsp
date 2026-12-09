<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>



<fmt:setLocale value="pt_BR" />

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a class="ativo" href="carrinho">Carrinho <span class="contador">${qtdeTotalItens}</span></a>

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
            <h2>Meu carrinho</h2>
            <p>Os dados abaixo são dinâmicos.</p>
        </div>
    </div>

    <div class="carrinho-layout">
        <section class="carrinho-produtos">
            <c:forEach items="${carrinho}" var="item">
                <article class="item-carrinho">
                    <div class="item-info">
                        <h3>${item.produto.nome}</h3>
                        <span>
                            <fmt:formatNumber value="${item.produto.preco}"
                            type="currency"
                            currencyCode="BRL" />
                        </span>
                    </div>
                    <div class="quantidade"><span>Quantidade</span><strong>${item.qtdeProdutoCarrinho}</strong></div>
                    <div class="subtotal"><span>Subtotal</span>
                        <strong>
                            <fmt:formatNumber value="${item.obterSubtotal()}"
                            type="currency"
                            currencyCode="BRL" />
                        </strong></div>
                    <button class="btn-remover" type="button" data-id="${item.produto.id}">Remover</button>
                </article>
            </c:forEach>
        </section>

        <aside class="resumo">
            <h3>Resumo do pedido</h3>
            <div class="resumo-linha"><span>Itens</span><strong>${qtdeTotalItens}</strong></div>
            <div class="resumo-linha total"><span>Total</span>
                <strong>
                    <fmt:formatNumber value="${valorTotalCarrinho}"
                            type="currency"
                            currencyCode="BRL" />
                </strong></div>
                <c:if test="${not empty sessionScope.carrinho}">
                    <a class="btn btn-primario btn-bloco" href="<c:url value='/checkout' />">
                        Finalizar compra
                    </a>
                </c:if>
            <a class="btn btn-secundario btn-bloco" href="produtos">Continuar comprando</a>
            <button class="btn btn-perigo btn-bloco" type="button">Limpar carrinho</button>
        </aside>
    </div>

</main>

<footer><div class="container">Programação para Web I
    <p>Aplicação iniciada em: <c:out value="${applicationScope.inicioAplicacao}" /></p>
    <p>Sessões ativas: <c:out value="${applicationScope.sessoesAtivas.get()}" /></p>
</div></footer>
<!-- Scripts para executar o método "DELETE" ao clicar nos botões de remover os itens do carrinho e de limpar o carrinho -->
<script>
    const botoesRemover = document.querySelectorAll(".btn-remover");

    botoesRemover.forEach(function (botao) {
        botao.addEventListener("click", function () {
            const id = botao.dataset.id;

            const url =
                "${pageContext.request.contextPath}/carrinho/itens?id="
                + encodeURIComponent(id);

            fetch(url, {
                method: "DELETE"
            }).then(function (response) {
                if (response.ok) {
                    window.location.reload();
                } else {
                    alert("Não foi possível remover o item.");
                }
            });
        });
    });

    const botaoLimparCarrinho =
        document.querySelector(".resumo .btn-perigo");

    botaoLimparCarrinho.addEventListener("click", function () {
        const url =
            "${pageContext.request.contextPath}/carrinho";

        fetch(url, {
            method: "DELETE"
        }).then(function (response) {
            if (response.ok) {
                window.location.reload();
            } else {
                alert("Não foi possível limpar o carrinho.");
            }
        });
    });
</script>
</body>
</html>
