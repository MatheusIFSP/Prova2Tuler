<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Novo Vendedor</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f8f9fa; }
        .container { max-width: 400px; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin: 0 auto; }
        h2 { text-align: center; color: #333; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #4b5563; }
        input[type="text"], input[type="number"] { width: 100%; padding: 8px; border: 1px solid #d1d5db; border-radius: 4px; box-sizing: border-box; }
        .btn { width: 100%; padding: 10px; background-color: #3b82f6; color: white; border: none; border-radius: 4px; font-weight: bold; cursor: pointer; }
        .btn:hover { background-color: #2563eb; }
        .back-link { display: block; text-align: center; margin-top: 15px; color: #6b7280; text-decoration: none; }
    </style>
</head>
<body>

    <div class="container">
        <h2>Cadastrar Vendedor</h2>
        <form action="novoSalesman" method="post">
            <div class="form-group">
                <label>ID do Vendedor:</label>
                <input type="number" name="salesmanId" required>
            </div>
            <div class="form-group">
                <label>Nome:</label>
                <input type="text" name="name" required>
            </div>
            <div class="form-group">
                <label>Cidade:</label>
                <input type="text" name="city" required>
            </div>
            <div class="form-group">
                <label>Comissão:</label>
                <input type="number" name="commission" step="0.01" required>
            </div>
            <button type="submit" class="btn">Salvar</button>
            <a href="listaSalesman" class="back-link">Cancelar</a>
        </form>
    </div>

</body>
</html>