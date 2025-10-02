<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.AsistenciaService" %>
<%@ page import="com.tecsup.demo.services.impl.AsistenciaServiceImpl" %>
<%@ page import="com.tecsup.demo.services.SesionClaseService" %>
<%@ page import="com.tecsup.demo.services.impl.SesionClaseServiceImpl" %>
<%@ page import="com.tecsup.demo.services.DetalleMatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Asistencia" %>
<%@ page import="com.tecsup.demo.model.entities.SesionClase" %>
<%@ page import="java.util.List" %>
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

    int codigoSesion = Integer.parseInt(request.getParameter("codigoSesion"));
    AsistenciaService servicio = new AsistenciaServiceImpl();
    SesionClaseService sesionService = new SesionClaseServiceImpl();
    SesionClase sesion = sesionService.buscar(codigoSesion);

    List<Asistencia> asistencias = servicio.listarPorSesion(codigoSesion);
%>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>Registro de Asistencia - <%=nombre %></title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
  <div class="row mt-5">
    <h1>Registro de Asistencia</h1>
    <p><strong>Fecha:</strong> <%=sesion.getFecha()%></p>
    <p><strong>Tema:</strong> <%=sesion.getTema()%></p>

    <div style="padding: 10px;">
      <button class="btn btn-danger"><a class="nav-link link-light" href="asistenciaInsertar.jsp?codigoSesion=<%=codigoSesion%>">Registrar Asistencia</a></button>
      <a class="btn btn-secondary" href="sesionMan.jsp">Volver</a>
    </div>

    <table class="table table-dark table-hover">
      <thead>
      <tr align="center">
        <th>CÓDIGO</th>
        <th>ALUMNO</th>
        <th>ESTADO</th>
        <th>ACCIONES</th>
      </tr>
      </thead>
      <tbody>
      <%
        int totalAsistencias = 0;
        int totalFaltas = 0;
        int totalTardanzas = 0;

        for (Asistencia asistencia : asistencias) {
          if (asistencia.getEstado().equals("asistio")) totalAsistencias++;
          else if (asistencia.getEstado().equals("falta")) totalFaltas++;
          else if (asistencia.getEstado().equals("tardanza")) totalTardanzas++;
      %>
      <tr>
        <td><%=asistencia.getCodigo() %></td>
        <td><%=asistencia.getNombresAlumno() %> <%=asistencia.getApellidosAlumno() %></td>
        <td>
          <% if (asistencia.getEstado().equals("asistio")) { %>
          <span class="badge bg-success">Asistió</span>
          <% } else if (asistencia.getEstado().equals("falta")) { %>
          <span class="badge bg-danger">Falta</span>
          <% } else if (asistencia.getEstado().equals("tardanza")) { %>
          <span class="badge bg-warning">Tardanza</span>
          <% } else { %>
          <span class="badge bg-info"><%=asistencia.getEstado()%></span>
          <% } %>
        </td>
        <td>
          <a class="btn btn-warning btn-sm" href="asistenciaActualizar.jsp?id=<%=asistencia.getCodigo()%>&codigoSesion=<%=codigoSesion%>">
            <i class="fa-solid fa-pencil"></i>Editar</a>
          <a class="btn btn-danger btn-sm" href="asistenciaController?accion=eliminar&id=<%=asistencia.getCodigo()%>&codigoSesion=<%=codigoSesion%>"
             onclick="return confirm('¿Desea eliminar este registro?')">
            <i class="fa-solid fa-trash"></i>Eliminar</a>
        </td>
      </tr>
      <% } %>
      </tbody>
    </table>

    <div class="row mt-3">
      <div class="col-md-12">
        <div class="alert alert-info">
          <strong>Resumen:</strong>
          Asistencias: <%=totalAsistencias%> |
          Faltas: <%=totalFaltas%> |
          Tardanzas: <%=totalTardanzas%> |
          Total: <%=asistencias.size()%>
        </div>
      </div>
    </div>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
<% } %>
</html>