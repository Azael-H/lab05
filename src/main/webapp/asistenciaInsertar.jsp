<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.DetalleMatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.services.SesionClaseService" %>
<%@ page import="com.tecsup.demo.services.impl.SesionClaseServiceImpl" %>
<%@ page import="com.tecsup.demo.services.MatriculaService" %>
<%@ page import="com.tecsup.demo.services.impl.MatriculaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.DetalleMatricula" %>
<%@ page import="com.tecsup.demo.model.entities.SesionClase" %>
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
        int codigoSesion = Integer.parseInt(request.getParameter("codigoSesion"));

        SesionClaseService sesionService = new SesionClaseServiceImpl();
        SesionClase sesion = sesionService.buscar(codigoSesion);

        MatriculaService matriculaService = new MatriculaServiceImpl();
        DetalleMatriculaService detalleService = new DetalleMatriculaServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Registrar Asistencia</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">REGISTRAR ASISTENCIA</h3>
                    <p>Sesión: <%=sesion.getTema()%> - <%=sesion.getFecha()%></p>
                </div>
                <div class="card-body">
                    <form action="asistenciaController">
                        <input type="hidden" name="txtSesion" value="<%=codigoSesion%>">
                        <input type="hidden" name="codigoSesion" value="<%=codigoSesion%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Alumno (Detalle):</label>
                            <select class="form-control" name="txtDetalle" required>
                                <option value="">Seleccione alumno...</option>
                                <%
                                    // Listar todas las matrículas del periodo de la sesión
                                    for (Matricula matricula : matriculaService.listarPorPeriodo(sesion.getCodigoPeriodo())) {
                                        // Para cada matrícula, buscar los detalles del curso de la sesión
                                        for (DetalleMatricula detalle : detalleService.listarPorMatricula(matricula.getCodigo())) {
                                            if (detalle.getCodigoCurso().equals(sesion.getCodigoCurso()) &&
                                                    detalle.getEstado().equals("matriculado")) {
                                %>
                                <option value="<%=detalle.getCodigo()%>">
                                    <%=matricula.getNombresAlumno()%> <%=matricula.getApellidosAlumno()%>
                                </option>
                                <%
                                            }
                                        }
                                    }
                                %>
                            </select>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Estado:</label>
                            <select class="form-control" name="txtEstado" required>
                                <option value="">Seleccione...</option>
                                <option value="asistio">Asistió</option>
                                <option value="falta">Falta</option>
                                <option value="tardanza">Tardanza</option>
                                <option value="justificada">Justificada</option>
                            </select>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Registrar"/>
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