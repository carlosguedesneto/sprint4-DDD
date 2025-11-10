<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Sprint4 consultas</title></head>
<body>
<h1>Servlet consultas</h1>
<h2>criar consulta</h2>
<form action="consultas" method="post">
  nome: <input name="nome"><br>
  cpf: <input name="cpf"><br>
  telefone: <input name="telefone"><br>
  data (yyyy-mm-dd): <input name="data"><br>
  hora (HH:mm): <input name="hora"><br>
  especialidade: <input name="especialidade"><br>
  <button type="submit">criar</button>
</form>
<h2>listar consultas</h2>
<a href="consultas">listar</a>
</body>
</html>
