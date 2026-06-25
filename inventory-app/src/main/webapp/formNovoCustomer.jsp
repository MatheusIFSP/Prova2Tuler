<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Salesman" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Novo Cliente</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f8f9fa; }
        .container { max-width: 400px; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin: 0 auto; }
        h2 { text-align: center; color: #333; margin-bottom: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #4b5563; }
        input[type="text"], input[type="number"], select { width: 100%; padding: 8px; border: 1px solid #d1d5db; border-radius: 4px; box-sizing: border-box; background-color: white; }
        .btn { width: 100%; padding: 10px; background-color: #3b82f6; color: white; border: none; border-radius: 4px; font-weight: bold; cursor: pointer; margin-top: 10px; }
        .btn:hover { background-color: #2563eb; }
        .back-link { display: block; text-align: center; margin-top: 15px; color: #6b7280; text-decoration: none; }
    </style>
</head>
<body>

    <div class="container">
        <h2>Cadastrar Cliente</h2>
        <form action="novoCustomer" method="post">
            <div class="form-group">
                <label>ID do Cliente:</label>
                <input type="number" name="customerId" required>
            </div>
            <div class="form-group">
                <label>Nome do Cliente:</label>
                <input type="text" name="custName" required>
            </div>
            <div class="form-group">
                <label>Cidade:</label>
                <input type="text" name="city" required>
            </div>
            <div class="form-group">
                <label>Grade (Nível):</label>
                <input type="number" name="grade" min="1" max="999" required>
            </div>
            <div class="form-group">
                <label>Vendedor Responsável:</label>
                <select name="salesmanId" required>
                    <option value="">-- Selecione um Vendedor --</option>
                    <%
                        List<Salesman> salesmen = (List<Salesman>) request.getAttribute("salesmen");
                        if (salesmen != null) {
                            for (Salesman s : salesmen) {
                    %>
                    <option value="<%= s.getSalesmanId() %>"><%= s.getName() %> (ID: <%= s.getSalesmanId() %>)</option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>
            <button type="submit" class="btn">Salvar</button>
            <a href="listaCustomer" class="back-link">Cancelar</a>
        </form>
    </div>

</body>
</html>