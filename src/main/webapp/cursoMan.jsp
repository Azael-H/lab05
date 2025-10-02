<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.CursoService" %>
<%@ page import="com.tecsup.demo.services.impl.CursoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Curso" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("eladministrador")==null){
        response.sendRedirect("error.jsp");
    }else{
        Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();
        CursoService servicio = new CursoServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Mantenimiento de Cursos - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Gestión de Cursos</h1>
        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="cursoInsertar.jsp">Nuevo Curso</a></button>
            <a class="btn btn-primary" href="evaluacionMan.jsp">Gestionar Evaluaciones</a>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>NOMBRE</th>
                <th>CRÉDITOS</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (Curso curso : servicio.listar()) { %>
            <tr>
                <td><%=curso.getCodigo() %></td>
                <td><%=curso.getNombre() %></td>
                <td><%=curso.getCreditos() %></td>
                <td>
                    <a class="btn btn-info btn-sm" href="evaluacionMan.jsp?codigoCurso=<%=curso.getCodigo() %>">
                        <i class="fa-solid fa-list-check"></i> Evaluaciones</a>
                    <a class="btn btn-warning btn-sm" href="cursoActualizar.jsp?id=<%=curso.getCodigo() %>">
                        <i class="fa-solid fa-pencil"></i> Editar</a>
                    <a class="btn btn-danger btn-sm" href="cursoEliminar.jsp?id=<%=curso.getCodigo() %>">
                        <i class="fa-solid fa-trash"></i> Eliminar</a>
                </td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
<% } %>
</html>