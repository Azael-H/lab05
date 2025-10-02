<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.DetalleMatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.services.MatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.MatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.DetalleMatricula" %>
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

        int codigoMatricula = Integer.parseInt(request.getParameter("codigoMatricula"));
        DetalleMatriculaService servicio = new DetalleMatriculaServiceImpl();
        MatriculaService matriculaService = new MatriculaServiceImpl();
        Matricula matricula = matriculaService.buscar(codigoMatricula);
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Cursos Matriculados - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Cursos - Matrícula #<%=codigoMatricula%></h1>
        <p><strong>Alumno:</strong> <%=matricula.getNombresAlumno()%> <%=matricula.getApellidosAlumno()%></p>
        <p><strong>Periodo:</strong> <%=matricula.getNombrePeriodo()%></p>

        <div style="padding: 10px;">
            <button class="btn btn-danger"><a class="nav-link link-light" href="detalleMatriculaInsertar.jsp?codigoMatricula=<%=codigoMatricula%>">Agregar Curso</a></button>
            <a class="btn btn-secondary" href="matriculaMan.jsp">Volver</a>
        </div>

        <table class="table table-dark table-hover">
            <thead>
            <tr align="center">
                <th>CÓDIGO</th>
                <th>CURSO</th>
                <th>CRÉDITOS</th>
                <th>ESTADO</th>
                <th>ACCIONES</th>
            </tr>
            </thead>
            <tbody>
            <% for (DetalleMatricula detalle : servicio.listarPorMatricula(codigoMatricula)) { %>
            <tr>
                <td><%=detalle.getCodigo() %></td>
                <td><%=detalle.getNombreCurso() %></td>
                <td><%=detalle.getCreditosCurso() %></td>
                <td><%=detalle.getEstado() %></td>
                <td>
                    <a class="btn btn-primary btn-sm" href="notaMan.jsp?codigoDetalle=<%=detalle.getCodigo() %>">
                        <i class="fa-solid fa-clipboard"></i>Notas</a>
                    <a class="btn btn-danger btn-sm" href="detalleMatriculaController?accion=eliminar&id=<%=detalle.getCodigo()%>&codigoMatricula=<%=codigoMatricula%>"
                       onclick="return confirm('¿Desea retirar este curso?')">
                        <i class="fa-solid fa-trash"></i>Retirar</a>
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