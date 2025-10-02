<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.EvaluacionService" %>
<%@ page import="com.tecsup.demo.services.impl.EvaluacionServiceImpl" %>
<%@ page import="com.tecsup.demo.services.DetalleMatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Evaluacion" %>
<%@ page import="com.tecsup.demo.model.entities.DetalleMatricula" %>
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
        int codigoDetalle = Integer.parseInt(request.getParameter("codigoDetalle"));

        DetalleMatriculaService detalleService = new DetalleMatriculaServiceImpl();
        DetalleMatricula detalle = detalleService.buscar(codigoDetalle);

        EvaluacionService evaluacionService = new EvaluacionServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Agregar Nota</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">AGREGAR NOTA</h3>
                    <p>Curso: <%=detalle.getNombreCurso()%></p>
                </div>
                <div class="card-body">
                    <form action="notaController">
                        <input type="hidden" name="txtDetalle" value="<%=codigoDetalle%>">
                        <input type="hidden" name="codigoDetalle" value="<%=codigoDetalle%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Evaluación:</label>
                            <select class="form-control" name="txtEvaluacion" required>
                                <option value="">Seleccione evaluación...</option>
                                <% for (Evaluacion evaluacion : evaluacionService.listarPorCurso(detalle.getCodigoCurso())) { %>
                                <option value="<%=evaluacion.getCodigo()%>"><%=evaluacion.getNombre()%> (Peso: <%=evaluacion.getPeso()%>%)</option>
                                <% } %>
                            </select>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Nota:</label>
                            <input class="form-control" type="number" step="0.01" min="0" max="20" name="txtNota" placeholder="0.00" required>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Registrar Nota"/>
                            <a class="btn btn-secondary" href="notaMan.jsp?codigoDetalle=<%=codigoDetalle%>">Cancelar</a>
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