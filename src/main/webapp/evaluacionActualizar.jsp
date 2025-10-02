<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.EvaluacionService" %>
<%@ page import="com.tecsup.demo.services.impl.EvaluacionServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Evaluacion" %>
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
        String codigoCurso = request.getParameter("codigoCurso");

        EvaluacionService servicio = new EvaluacionServiceImpl();
        Evaluacion evaluacion = servicio.buscar(id);
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Actualizar Evaluación</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">ACTUALIZAR EVALUACIÓN</h3>
                </div>
                <div class="card-body">
                    <form action="evaluacionController">
                        <input type="hidden" name="txtCodigo" value="<%=evaluacion.getCodigo()%>">
                        <input type="hidden" name="codigoCurso" value="<%=codigoCurso%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Curso:</label>
                            <input class="form-control" type="text" value="<%=evaluacion.getCodigoCurso()%>" readonly>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Nombre:</label>
                            <input class="form-control" type="text" name="txtNombre" value="<%=evaluacion.getNombre()%>" autofocus required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Peso (%):</label>
                            <input class="form-control" type="number" step="0.01" min="0" max="100" name="txtPeso" value="<%=evaluacion.getPeso()%>" required>
                        </div>
                        <input name="accion" type="hidden" value="actualizar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Actualizar"/>
                            <a class="btn btn-secondary" href="evaluacionMan.jsp?codigoCurso=<%=codigoCurso%>">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
<% } %>