<%-- 
    Document   : erro
    Created on : 13 de set. de 2024, 09:29:12
    Author     : alunocmc
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Erro</title>
    </head>
    <body>
       <%-- Pegando o objeto no atributo erro --%>
        <% Exception erro = (Exception)request.getAttribute("erro"); %>
        <%-- <%= significa o mesmo comando do print out (exibir) --%>
        <%--recebendo a mensagem de erro --%>
        <h1 style ="color: red;"Erro:<%= erro.getMessage()%></h1>
    </body>
</html>
