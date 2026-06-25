<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Salesman" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Vendedores</title>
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
        <h2>Lista de Vendedores</h2>
        <div>
            <a href="formNovoSalesman.jsp" class="btn">+ Novo Vendedor</a>
            <a href="index.html" style="margin-left: 15px; color: #475569; text-decoration: none;">← Início</a>
        </div>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Cidade</th>
                <th>Comissão</th>
                <th>Ações</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Salesman> lista = (List<Salesman>) request.getAttribute("salesmen");
                if (lista != null && !lista.isEmpty()) {
                    for (Salesman s : lista) {
            %>
            <tr>
                <td><%= s.getSalesmanId() %></td>
                <td><%= s.getName() %></td>
                <td><%= s.getCity() %></td>
                <td><%= s.getCommission() %></td>
                <td>
                    <a href="removeSalesman?id=<%= s.getSalesmanId() %>" class="btn-danger" onclick="return confirm('Deseja remover este vendedor?');">Remover</a>
                </td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr>
                <td colspan="5" style="text-align: center; color: #64748b; padding: 30px;">Nenhum vendedor cadastrado.</td>
            </tr>
            <% } %>
        </tbody>
    </table>

</body>
</html>