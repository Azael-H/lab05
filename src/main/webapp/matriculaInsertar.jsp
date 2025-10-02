<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.PeriodoAcademicoService" %>
<%@ page import="com.tecsup.demo.services.impl.PeriodoAcademicoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.PeriodoAcademico" %>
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
        PeriodoAcademicoService periodoService = new PeriodoAcademicoServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Nueva Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">NUEVA MATRÍCULA</h3>
                </div>
                <div class="card-body">
                    <form action="matriculaController">
                        <div class="input-group mt-2">
                            <label class="input-group-text">Código Alumno:</label>
                            <input class="form-control" type="text" name="txtAlumno" placeholder="Código del alumno" autofocus required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Periodo:</label>
                            <select class="form-control" name="txtPeriodo" required>
                                <option value="">Seleccione...</option>
                                <% for (PeriodoAcademico periodo : periodoService.listar()) {
                                    if (periodo.getEstado().equals("A")) { %>
                                <option value="<%=periodo.getCodigo()%>"><%=periodo.getNombre()%></option>
                                <% } } %>
                            </select>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Fecha:</label>
                            <input class="form-control" type="date" name="txtFecha" required>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Matricular"/>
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