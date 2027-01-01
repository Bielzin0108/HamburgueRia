<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--
  Created by IntelliJ IDEA.
  User: pedro
  Date: 6/29/2024
  Time: 4:18 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/login.css">
</head>
<body>
<div class="container">
    <div class="image">
        <img src="img/BurgerLogin.png" alt="Hamburguer Gigante"/>
    </div>
    <div class="form-container">
        <div class="logo">
            <h1>Boas-vindas!</h1>
        </div>
        <c:if test="${not empty successMessage}"><p role="status" style="color:#1b7f3b;margin-left:84px"><c:out value="${successMessage}"/></p></c:if>
        <c:if test="${not empty errorMessage}"><p role="alert" style="color:#c0262d;margin-left:84px"><c:out value="${errorMessage}"/></p></c:if>
        <form action="/login" method="post">
            <div class="input-group">
                <label for="email">E-mail</label>
                <input type="email" id="email" name="email" placeholder="Insira o e-mail" required/>
            </div>
            <div class="input-group">
                <label for="senha">Senha</label>
                <input type="password" id="senha" name="senha" placeholder="Insira a senha" required/>
                <span class="inline-text">
                    <span class="gray-text">ou </span>
                    <a class="highlight-text" href="/cadastro">cadastre-se</a>
                </span>
            </div>
            <div class="input-group">
                <button type="submit" class="submit-button">Sign in</button>
            </div>
        </form>
    </div>
</div>
</body>

</html>

