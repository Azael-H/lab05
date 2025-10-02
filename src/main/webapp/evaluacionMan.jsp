<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.EvaluacionService" %>
<%@ page import="com.tecsup.demo.services.impl.EvaluacionServiceImpl" %>
<%@ page import="com.tecsup.demo.services.CursoService" %>
<%@ page import="com.tecsup.demo.services.impl.CursoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Evaluacion" %>
<%@ page import="com.tecsup.demo.model.entities.Curso" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
  HttpSession misesion = request.getSession();
  if(misesion.getAttribute("eladministrador")==null){
    response.sendRedirect("error.jsp");
  }else{
    Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
    String nombre = adm.getNombres() + " " + adm.getApellidos();

    String codigoCurso = request.getParameter("codigoCurso");
    EvaluacionService servicio = new EvaluacionServiceImpl();
    CursoService cursoService = new CursoServiceImpl();

    Curso curso = null;
    if (codigoCurso != null) {
      curso = cursoService.buscar(codigoCurso);
    }
%>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>Gestión de Evaluaciones - <%=nombre %></title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
  <div class="row mt-5">
    <h1>Gestión de Evaluaciones</h1>

    <% if (curso != null) { %>
    <p><strong>Curso:</strong> <%=curso.getNombre()%></p>
    <div style="padding: 10px;">
      <button class="btn btn-danger"><a class="nav-link link-light" href="evaluacionInsertar.jsp?codigoCurso=<%=codigoCurso%>">Nueva Evaluación</a></button>
      <a class="btn btn-secondary" href="cursoMan.jsp">Volver a Cursos</a>
    </div>

    <table class="table table-dark table-hover">
      <thead>
      <tr align="center">
        <th>CÓDIGO</th>
        <th>NOMBRE</th>
        <th>PESO (%)</th>
        <th>ACCIONES</th>
      </tr>
      </thead>
      <tbody>
      <%
        double pesoTotal = 0;
        for (Evaluacion evaluacion : servicio.listarPorCurso(codigoCurso)) {
          pesoTotal += evaluacion.getPeso();
      %>
      <tr>
        <td><%=evaluacion.getCodigo() %></td>
        <td><%=evaluacion.getNombre() %></td>
        <td><%=evaluacion.getPeso() %>%</td>
        <td>
          <a class="btn btn-warning btn-sm" href="evaluacionActualizar.jsp?id=<%=evaluacion.getCodigo()%>&codigoCurso=<%=codigoCurso%>">
            <i class="fa-solid fa-pencil"></i>Editar</a>
          <a class="btn btn-danger btn-sm" href="evaluacionController?accion=eliminar&id=<%=evaluacion.getCodigo()%>&codigoCurso=<%=codigoCurso%>"
             onclick="return confirm('¿Desea eliminar esta evaluación?')">
            <i class="fa-solid fa-trash"></i>Eliminar</a>
        </td>
      </tr>
      <% } %>
      <tr class="table-info">
        <td colspan="2"><strong>PESO TOTAL</strong></td>
        <td><strong><%=pesoTotal%>%</strong></td>
        <td></td>
      </tr>
      </tbody>
    </table>
    <% } else { %>
    <p>Seleccione un curso para gestionar sus evaluaciones.</p>
    <% } %>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
<% } %>
</html>