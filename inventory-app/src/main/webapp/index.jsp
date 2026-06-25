<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sistema de Inventário - Início</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }
        h2 {
            color: #333;
        }
        ul {
            list-style-type: none;
            padding: 0;
        }
        li {
            margin: 10px 0;
        }
        a {
            text-decoration: none;
            color: #0066cc;
            font-size: 18px;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <h2>Menu Principal - Controle de Inventário</h2>
    <hr>
    
    <ul>
        <li><a href="listaCustomer">📋 Listar Clientes (Customers)</a></li>
        <li><a href="listaSalesman">📋 Listar Vendedores (Salesmen)</a></li>
        <li><a href="listaOrder">📋 Listar Ordens de Vendas (Orders)</a></li>
    </ul>

</body>
</html>