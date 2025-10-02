<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.MatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.MatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Matricula" %>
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
        MatriculaService servicio = new MatriculaServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Matrículas - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Gestión de Matrículas</h1>
        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="matriculaInsertar.jsp">Nueva Matrícula</a></button>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>ALUMNO</th>
                <th>PERIODO</th>
                <th>FECHA</th>
                <th>ESTADO</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (Matricula matricula : servicio.listar()) { %>
            <tr>
                <td><%=matricula.getCodigo() %></td>
                <td><%=matricula.getNombresAlumno() %> <%=matricula.getApellidosAlumno() %></td>
                <td><%=matricula.getNombrePeriodo() %></td>
                <td><%=matricula.getFecha() %></td>
                <td><%=matricula.getEstado() %></td>
                <td>
                    <a class="btn btn-info btn-sm" href="detalleMatriculaMan.jsp?codigoMatricula=<%=matricula.getCodigo() %>">
                        <i class="fa-solid fa-list"></i>Cursos</a>
                    <a class="btn btn-warning btn-sm" href="matriculaActualizar.jsp?id=<%=matricula.getCodigo() %>">
                        <i class="fa-solid fa-pencil"></i>Editar</a>
                    <a class="btn btn-danger btn-sm" href="matriculaController?accion=eliminar&id=<%=matricula.getCodigo() %>"
                       onclick="return confirm('¿Desea anular esta matrícula?')">
                        <i class="fa-solid fa-trash"></i>Anular</a>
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