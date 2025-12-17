<%-- 
    Document   : sucesso
    Created on : 13 de set. de 2024, 09:22:23
    Author     : alunocmc
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sucesso</title>
    </head>
    <body>
        
        <h1 style ="color: blue;">O cliente foi <%= (String)request.getAttribute("mensagem" ) %>! </h1>
    </body>
</html>
