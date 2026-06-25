<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Order" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Ordens</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f8f9fa; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        h2 { color: #333; }
        table { width: 100%; border-collapse: collapse; background-color: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        th, td { padding: 12px 15px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background-color: #1e293b; color: white; font-weight: bold; }
        tr:hover { background-color: #f1f5f9; }
        .btn { display: inline-block; padding: 10px 15px; background-color: #3b82f6; color: white; text-decoration: none; border-radius: 6px; font-weight: bold; }
        .btn-danger { color: #ef4444; text-decoration: none; font-weight: bold; }
        .btn-danger:hover { text-decoration: underline; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Lista de Ordens de Venda</h2>
        <div>
            <a href="exibeFormOrder" class="btn">+ Nova Ordem</a>
            <a href="index.html" style="margin-left: 15px; color: #475569; text-decoration: none;">← Início</a>
        </div>
    </div>

    <table>
        <thead>
            <tr>
                <th>Nº Ordem</th>
                <th>Valor</th>
                <th>Data</th>
                <th>ID Cliente</th>
                <th>ID Vendedor</th>
                <th>Ações</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Order> lista = (List<Order>) request.getAttribute("orders");
                if (lista != null && !lista.isEmpty()) {
                    for (Order o : lista) {
            %>
            <tr>
                <td><%= o.getOrdNo() %></td>
                <td>R$ <%= o.getPurchAmt() %></td>
                <td><%= o.getOrdDate() %></td>
                <td><%= o.getCustomerId() %></td>
                <td><%= o.getSalesmanId() %></td>
                <td>
                    <a href="removeOrder?id=<%= o.getOrdNo() %>" class="btn-danger" onclick="return confirm('Deseja remover esta ordem?');">Remover</a>
                </td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr>
                <td colspan="6" style="text-align: center; color: #64748b; padding: 30px;">Nenhuma ordem cadastrada.</td>
            </tr>
            <% } %>
        </tbody>
    </table>

</body>
</html>