<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.SesionClaseService" %>
<%@ page import="com.tecsup.demo.services.impl.SesionClaseServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.SesionClase" %>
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
        SesionClaseService servicio = new SesionClaseServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Sesiones de Clase - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Gestión de Sesiones de Clase</h1>
        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="sesionInsertar.jsp">Nueva Sesión</a></button>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>CURSO</th>
                <th>PERIODO</th>
                <th>FECHA</th>
                <th>TEMA</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (SesionClase sesion : servicio.listar()) { %>
            <tr>
                <td><%=sesion.getCodigo() %></td>
                <td><%=sesion.getCodigoCurso() %></td>
                <td><%=sesion.getCodigoPeriodo() %></td>
                <td><%=sesion.getFecha() %></td>
                <td><%=sesion.getTema() %></td>
                <td>
                    <a class="btn btn-primary btn-sm" href="asistenciaMan.jsp?codigoSesion=<%=sesion.getCodigo() %>">
                        <i class="fa-solid fa-clipboard-check"></i>Asistencia</a>
                    <a class="btn btn-warning btn-sm" href="sesionActualizar.jsp?id=<%=sesion.getCodigo() %>">
                        <i class="fa-solid fa-pencil"></i>Editar</a>
                    <a class="btn btn-danger btn-sm" href="sesionController?accion=eliminar&id=<%=sesion.getCodigo() %>"
                       onclick="return confirm('¿Desea eliminar esta sesión?')">
                        <i class="fa-solid fa-trash"></i>Eliminar</a>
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