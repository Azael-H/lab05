<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.MatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.MatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Matricula" %>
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

    MatriculaService servicio = new MatriculaServiceImpl();
    Matricula matricula = servicio.buscar(id);
%>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
  <title>Actualizar Matrícula</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
  <div class="row">
    <div class="col-md-6 mx-auto">
      <div class="card text-center">
        <div class="card-header">
          <h3 class="text-uppercase">ACTUALIZAR ESTADO DE MATRÍCULA</h3>
        </div>
        <div class="card-body">
          <form action="matriculaController">
            <input type="hidden" name="txtCodigo" value="<%=matricula.getCodigo()%>">

            <div class="input-group mt-2">
              <label class="input-group-text">Alumno:</label>
              <input class="form-control" type="text" value="<%=matricula.getNombresAlumno()%> <%=matricula.getApellidosAlumno()%>" readonly>
            </div>
            <div class="input-group mt-2">
              <label class="input-group-text">Periodo:</label>
              <input class="form-control" type="text" value="<%=matricula.getNombrePeriodo()%>" readonly>
            </div>
            <div class="input-group mt-2">
              <label class="input-group-text">Estado:</label>
              <select class="form-control" name="txtEstado" required>
                <option value="activo" <%=matricula.getEstado().equals("activo") ? "selected" : ""%>>Activo</option>
                <option value="retirado" <%=matricula.getEstado().equals("retirado") ? "selected" : ""%>>Retirado</option>
              </select>
            </div>
            <input name="accion" type="hidden" value="actualizar"/>
            <div class="form-group mt-4 d-grid gap-2">
              <input class="btn btn-success" type="submit" value="Actualizar"/>
              <a class="btn btn-secondary" href="matriculaMan.jsp">Cancelar</a>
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