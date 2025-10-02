<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("eladministrador")==null){
        response.sendRedirect("error.jsp");
    }else{
        Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Intranet - Sistema Académico</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:100px;">
    <div class="row">
        <div class="col-12">
            <h1 class="text-center mb-4">Bienvenido, <%=nombre%></h1>
            <p class="text-center text-muted">Sistema de Gestión Académica</p>
        </div>
    </div>

    <div class="row mt-5">
        <!-- Card Periodos Académicos -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-primary">
                <div class="card-body">
                    <i class="fa-solid fa-calendar-days fa-3x text-primary mb-3"></i>
                    <h5 class="card-title">Periodos Académicos</h5>
                    <p class="card-text">Gestionar periodos y ciclos académicos</p>
                    <a href="periodoMan.jsp" class="btn btn-primary">Acceder</a>
                </div>
            </div>
        </div>

        <!-- Card Cursos -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-success">
                <div class="card-body">
                    <i class="fa-solid fa-book fa-3x text-success mb-3"></i>
                    <h5 class="card-title">Cursos</h5>
                    <p class="card-text">Administrar cursos y evaluaciones</p>
                    <a href="cursoMan.jsp" class="btn btn-success">Acceder</a>
                </div>
            </div>
        </div>

        <!-- Card Matrículas -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-warning">
                <div class="card-body">
                    <i class="fa-solid fa-user-graduate fa-3x text-warning mb-3"></i>
                    <h5 class="card-title">Matrículas</h5>
                    <p class="card-text">Gestionar matrículas de alumnos</p>
                    <a href="matriculaMan.jsp" class="btn btn-warning">Acceder</a>
                </div>
            </div>
        </div>

        <!-- Card Notas -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-info">
                <div class="card-body">
                    <i class="fa-solid fa-clipboard fa-3x text-info mb-3"></i>
                    <h5 class="card-title">Notas</h5>
                    <p class="card-text">Registrar y consultar calificaciones</p>
                    <a href="matriculaMan.jsp" class="btn btn-info">Acceder</a>
                </div>
            </div>
        </div>

        <!-- Card Asistencia -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-danger">
                <div class="card-body">
                    <i class="fa-solid fa-clipboard-check fa-3x text-danger mb-3"></i>
                    <h5 class="card-title">Asistencia</h5>
                    <p class="card-text">Control de asistencia por sesiones</p>
                    <a href="sesionMan.jsp" class="btn btn-danger">Acceder</a>
                </div>
            </div>
        </div>

        <!-- Card Reportes -->
        <div class="col-md-4 mb-3">
            <div class="card text-center border-secondary">
                <div class="card-body">
                    <i class="fa-solid fa-chart-bar fa-3x text-secondary mb-3"></i>
                    <h5 class="card-title">Reportes</h5>
                    <p class="card-text">Generar reportes y estadísticas</p>
                    <a href="#" class="btn btn-secondary">Próximamente</a>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Script de Bootstrap AL FINAL -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
<% } %>
</html>