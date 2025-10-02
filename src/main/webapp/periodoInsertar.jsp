<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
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
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Nuevo Periodo Académico</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">CREAR PERIODO ACADÉMICO</h3>
                </div>
                <div class="card-body">
                    <form action="periodoController">
                        <div class="input-group mt-2">
                            <label class="input-group-text">Nombre:</label>
                            <input class="form-control" type="text" name="txtNombre" placeholder="Ej: 2025-I" autofocus required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Fecha Inicio:</label>
                            <input class="form-control" type="date" name="txtFechaInicio" required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Fecha Fin:</label>
                            <input class="form-control" type="date" name="txtFechaFin" required>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Crear Periodo"/>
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