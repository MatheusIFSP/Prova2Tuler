<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<title>Editar Vendedor</title>
<style>
  body{font-family:'Segoe UI',sans-serif;background:#f0f2f5;margin:0}
  header{background:#1a1a2e;color:#fff;padding:.9rem 1.5rem;display:flex;align-items:center;justify-content:space-between}
  header a{color:#aab4ff;text-decoration:none;font-size:.85rem}
  main{max-width:500px;margin:2rem auto;padding:0 1rem}
  .card{background:#fff;border-radius:10px;padding:1.75rem;box-shadow:0 2px 8px rgba(0,0,0,.08)}
  h3{margin-bottom:1.2rem;color:#1a1a2e}
  .fg{margin-bottom:1rem}
  label{display:block;font-size:.82rem;font-weight:600;color:#444;margin-bottom:.3rem}
  input{width:100%;padding:.45rem .7rem;border:1px solid #ccc;border-radius:6px;font-size:.9rem;box-sizing:border-box}
  input:focus{outline:none;border-color:#4f6ef7}
  .actions{margin-top:1.2rem;display:flex;gap:.75rem}
  .btn{display:inline-block;padding:.45rem 1rem;border-radius:6px;font-size:.85rem;font-weight:600;text-decoration:none;cursor:pointer;border:none}
  .btn-primary{background:#4f6ef7;color:#fff} .btn-secondary{background:#ccc;color:#333}
</style>
</head>
<body>
<header>
  <span>Editar Vendedor</span>
  <a href="listaSalesman">&#8592; Voltar</a>
</header>
<main>
  <div class="card">
    <h3>Alterar Vendedor</h3>
    <form action="alteraSalesman" method="post">
      <div class="fg">
        <label>ID do Vendedor</label>
        <input type="number" name="salesmanId" value="${salesman.salesmanId}" readonly>
      </div>
      <div class="fg">
        <label>Nome</label>
        <input type="text" name="name" maxlength="30" value="${salesman.name}" required>
      </div>
      <div class="fg">
        <label>Cidade</label>
        <input type="text" name="city" maxlength="15" value="${salesman.city}">
      </div>
      <div class="fg">
        <label>Comissao</label>
        <input type="number" step="0.01" name="commission" value="${salesman.commission}">
      </div>
      <div class="actions">
        <input class="btn btn-primary" type="submit" value="Salvar">
        <a class="btn btn-secondary" href="listaSalesman">Cancelar</a>
      </div>
    </form>
  </div>
</main>
</body>
</html>
