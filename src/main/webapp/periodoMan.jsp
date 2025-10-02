<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.PeriodoAcademicoService" %>
<%@ page import="com.tecsup.demo.services.impl.PeriodoAcademicoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.PeriodoAcademico" %>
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
        PeriodoAcademicoService servicio = new PeriodoAcademicoServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Periodos Académicos - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Gestión de Periodos Académicos</h1>
        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="periodoInsertar.jsp">Nuevo Periodo</a></button>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>NOMBRE</th>
                <th>FECHA INICIO</th>
                <th>FECHA FIN</th>
                <th>ESTADO</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (PeriodoAcademico periodo : servicio.listar()) { %>
            <tr>
                <td><%=periodo.getCodigo() %></td>
                <td><%=periodo.getNombre() %></td>
                <td><%=periodo.getFechaInicio() %></td>
                <td><%=periodo.getFechaFin() %></td>
                <td>
                    <% if(periodo.getEstado().equals("A")) { %>
                    <span class="badge bg-success">Activo</span>
                    <% } else { %>
                    <span class="badge bg-secondary">Inactivo</span>
                    <% } %>
                </td>
                <td>
                    <a class="btn btn-warning btn-sm" href="periodoActualizar.jsp?id=<%=periodo.getCodigo() %>">
                        <i class="fa-solid fa-pencil"></i> Editar</a>

                    <% if(periodo.getEstado().equals("A")) { %>
                    <a class="btn btn-danger btn-sm" href="periodoController?accion=eliminar&id=<%=periodo.getCodigo() %>"
                       onclick="return confirm('¿Desea desactivar este periodo?')">
                        <i class="fa-solid fa-ban"></i> Desactivar</a>
                    <% } else { %>
                    <a class="btn btn-success btn-sm" href="periodoController?accion=activar&id=<%=periodo.getCodigo() %>"
                       onclick="return confirm('¿Desea reactivar este periodo?')">
                        <i class="fa-solid fa-check-circle"></i> Activar</a>
                    <% } %>

                    <a class="btn btn-dark btn-sm" href="periodoController?accion=eliminar_fisico&id=<%=periodo.getCodigo() %>"
                       onclick="return confirm('⚠️ ADVERTENCIA: Esto eliminará el periodo PERMANENTEMENTE.\n\n¿Está seguro?')">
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