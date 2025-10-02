<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.AsistenciaService" %>
<%@ page import="com.tecsup.demo.services.impl.AsistenciaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Asistencia" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
  HttpSession misesion = request.getSession();
  if (misesion.getAttribute("eladministrador") == null) {
    response.sendRedirect("error.jsp");
  } else {
    Administrador adm = (Administrador) misesion.getAttribute("eladministrador");
    String nombre = adm.getNombres() + " " + adm.getApellidos();
    int id = Integer.parseInt(request.getParameter("id"));
    int codigoSesion = Integer.parseInt(request.getParameter("codigoSesion"));

    AsistenciaService servicio = new AsistenciaServiceImpl();
    Asistencia asistencia = servicio.buscar(id);
%>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>Actualizar Asistencia</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
  <div class="row">
    <div class="col-md-6 mx-auto">
      <div class="card text-center">
        <div class="card-header">
          <h3 class="text-uppercase">ACTUALIZAR ASISTENCIA</h3>
        </div>
        <div class="card-body">
          <form action="asistenciaController">
            <input type="hidden" name="txtCodigo" value="<%=asistencia.getCodigo()%>">
            <input type="hidden" name="codigoSesion" value="<%=codigoSesion%>">

            <div class="input-group mt-2">
              <label class="input-group-text">Alumno:</label>
              <input class="form-control" type="text" value="<%=asistencia.getNombresAlumno()%> <%=asistencia.getApellidosAlumno()%>" readonly>
            </div>
            <div class="input-group mt-2">
              <label class="input-group-text">Estado:</label>
              <select class="form-control" name="txtEstado" required>
                <option value="asistio" <%=asistencia.getEstado().equals("asistio") ? "selected" : ""%>>Asistió</option>
                <option value="falta" <%=asistencia.getEstado().equals("falta") ? "selected" : ""%>>Falta</option>
                <option value="tardanza" <%=asistencia.getEstado().equals("tardanza") ? "selected" : ""%>>Tardanza</option>
                <option value="justificada" <%=asistencia.getEstado().equals("justificada") ? "selected" : ""%>>Justificada</option>
              </select>
            </div>
            <input name="accion" type="hidden" value="actualizar"/>
            <div class="form-group mt-4 d-grid gap-2">
              <input class="btn btn-success" type="submit" value="Actualizar"/>
              <a class="btn btn-secondary" href="asistenciaMan.jsp?codigoSesion=<%=codigoSesion%>">Cancelar</a>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
<% } %>