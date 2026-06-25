<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Customer" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Clientes</title>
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
        <h2>Lista de Clientes</h2>
        <div>
            <a href="exibeFormCustomer" class="btn">+ Novo Cliente</a>
            <a href="index.html" style="margin-left: 15px; color: #475569; text-decoration: none;">← Início</a>
        </div>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Cidade</th>
                <th>Grade</th>
                <th>ID Vendedor</th>
                <th>Ações</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Customer> lista = (List<Customer>) request.getAttribute("customers");
                if (lista != null && !lista.isEmpty()) {
                    for (Customer c : lista) {
            %>
            <tr>
                <td><%= c.getCustomerId() %></td>
                <td><%= c.getCustName() %></td>
                <td><%= c.getCity() %></td>
                <td><%= c.getGrade() %></td>
                <td><%= c.getSalesmanId() %></td>
                <td>
                    <a href="removeCustomer?id=<%= c.getCustomerId() %>" class="btn-danger" onclick="return confirm('Deseja remover este cliente?');">Remover</a>
                </td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr>
                <td colspan="6" style="text-align: center; color: #64748b; padding: 30px;">Nenhum cliente cadastrado.</td>
            </tr>
            <% } %>
        </tbody>
    </table>

</body>
</html>