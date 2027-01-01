<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="pt_BR"/>
<%--
  Created by IntelliJ IDEA.
  User: pedro
  Date: 8/6/2024
  Time: 6:57 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Carrinho</title>
    <link rel="stylesheet" href="css/cart.css">
</head>
<body>
<div class="container">
    <div class="header-container">
        <div class="options-container">
            <a href="home?type=BURGERS">Início</a>
            <a href="home?type=BURGERS">Cardápio</a>
            <a href="/about">Quem somos</a>
            <c:set var="user" value="${sessionScope.user}"/>
            <c:choose>
                <c:when test="${user != null}">
                    <a href="/cart">
                        <img src="img/shopping-cart%20(2).png" alt="Imagem do carrinho de compras">
                    </a>
                        <a href="/logout">Sair</a>
                </c:when>
                <c:otherwise>
                    <a href="/login">
                        <button>
                            Fazer Login
                        </button>
                    </a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <div class="content-container">
        <div>
            <h1>Meu Carrinho</h1>
            <div class="draw-line"></div>
        </div>
        <c:if test="${not empty param.pedido}"><p role="status" class="cart-message">Pedido <c:out value="${param.pedido}"/> concluído. Obrigado!</p></c:if>
        <c:if test="${not empty param.erro}"><p role="alert" class="cart-message error"><c:choose>
            <c:when test="${param.erro == 'endereco'}">Escolha um endereço de entrega.</c:when>
            <c:when test="${param.erro == 'cadastro'}">Confira o CEP (00000-000), a rua e o bairro.</c:when>
            <c:when test="${param.erro == 'limite'}">Você já tem 5 endereços cadastrados.</c:when>
            <c:otherwise>Seu carrinho está vazio.</c:otherwise>
        </c:choose></p></c:if>
        <div class="cart-container">
            <c:if test="${empty productsCart}"><p>Seu carrinho está vazio. <a href="/home">Ver cardápio</a></p></c:if>
            <c:forEach var="item" items="${productsCart}">

                <div class="prod-row">
                    <div class="prod-column">
                        <span class="prod-type">${item.type}</span>
                        <span class="prod-name">${item.name}</span>
                        <span class="prod-description">${item.description}</span>
                        <span class="prod-price">${quantities[item.id]} x R$ <fmt:formatNumber value="${item.price}" minFractionDigits="2" maxFractionDigits="2"/></span>
                    </div>
                    <form action="/customer-filter/order-product" method="post">
                        <input type="hidden" name="product_id" value="${item.id}">
                        <button type="submit" name="remove" value="1" class="remove-item">
                            <img src="img/trash-2.png" alt="Remover ${item.name}">
                        </button>
                    </form>
                </div>
            </c:forEach>

        </div>
        <form action="/customer-filter/order" method="post">
            <div class="address-container">
                <h1 class="address-title">Endereço</h1>
                <div class="address-list">
                    <c:forEach var="address" items="${addresses}">
                        <div class="address-content">
                            <input type="radio" name="selectedAddress" value="${address.id}" required>
                            <span><c:out value="${address.street}"/><br><c:out value="${address.cep} - ${address.neighborhood}"/></span>
                        </div>
                    </c:forEach>
                </div>


            </div>
            <div class="price-container">
                <span>Subtotal</span>
                <span class="subtotal-content">R$ <fmt:formatNumber value="${subtotal}" minFractionDigits="2" maxFractionDigits="2"/></span>

            </div>
            <button class="finish-order" type="submit">
                Concluir Pedido
            </button>
        </form>
        <div class="address-container">
            <h2 class="address-title">Novo endereço</h2>
            <form class="form-address new-address" action="/customer-filter/address" method="post">
                <input name="cep" placeholder="CEP (00000-000)" aria-label="CEP" pattern="[0-9]{5}-?[0-9]{3}" required>
                <input name="street" placeholder="Rua e número" aria-label="Rua e número" maxlength="150" required>
                <input name="neighborhood" placeholder="Bairro" aria-label="Bairro" maxlength="55" required>
                <button class="finish-order" type="submit">Salvar endereço</button>
            </form>
        </div>
    </div><!-- Fecha content-container -->

    <div class="footer-container">
        <div class="footer-rights">
            <span>Hamburgu&Ria 2024 - Todos os direitos reservados</span>
        </div>
        <div class="footer-about">
            <span>Todas as imagens são meramente ilustrativas. A Hamburgu&Ria é uma rede de franquias especializada em
                Hambúrgueres com sabores especias como o de <br> Costela, Salmão, Duplo Bacon e entre outros. Devore na
                unidade mais próxima de você! </span>
        </div>
    </div> <!-- Fecha footer-container -->
</div> <!-- Fecha container -->
</body>
</html>
