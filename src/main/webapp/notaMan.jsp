<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.NotaService" %>
<%@ page import="com.tecsup.demo.services.impl.NotaServiceImpl" %>
<%@ page import="com.tecsup.demo.services.DetalleMatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Nota" %>
<%@ page import="com.tecsup.demo.model.entities.DetalleMatricula" %>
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

        int codigoDetalle = Integer.parseInt(request.getParameter("codigoDetalle"));
        NotaService servicio = new NotaServiceImpl();
        DetalleMatriculaService detalleService = new DetalleMatriculaServiceImpl();
        DetalleMatricula detalle = detalleService.buscar(codigoDetalle);

        double promedio = servicio.calcularPromedioPonderado(codigoDetalle);
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Notas - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Notas del Curso</h1>
        <p><strong>Curso:</strong> <%=detalle.getNombreCurso()%></p>
        <p><strong>Promedio Ponderado:</strong> <span class="badge bg-primary"><%=String.format("%.2f", promedio)%></span></p>

        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="notaInsertar.jsp?codigoDetalle=<%=codigoDetalle%>">Agregar Nota</a></button>
            <a class="btn btn-secondary" href="detalleMatriculaMan.jsp?codigoMatricula=<%=detalle.getCodigoMatricula()%>">Volver</a>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>EVALUACIÓN</th>
                <th>PESO (%)</th>
                <th>NOTA</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (Nota nota : servicio.listarPorDetalle(codigoDetalle)) { %>
            <tr>
                <td><%=nota.getCodigo() %></td>
                <td><%=nota.getNombreEvaluacion() %></td>
                <td><%=nota.getPesoEvaluacion() %>%</td>
                <td><strong><%=nota.getNota() %></strong></td>
                <td>
                    <a class="btn btn-warning btn-sm" href="notaActualizar.jsp?id=<%=nota.getCodigo()%>&codigoDetalle=<%=codigoDetalle%>">
                        <i class="fa-solid fa-pencil"></i>Editar</a>
                    <a class="btn btn-danger btn-sm" href="notaController?accion=eliminar&id=<%=nota.getCodigo()%>&codigoDetalle=<%=codigoDetalle%>"
                       onclick="return confirm('¿Desea eliminar esta nota?')">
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