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
        String codigoCurso = request.getParameter("codigoCurso");
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Nueva Evaluación</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">NUEVA EVALUACIÓN</h3>
                </div>
                <div class="card-body">
                    <form action="evaluacionController">
                        <input type="hidden" name="txtCurso" value="<%=codigoCurso%>">
                        <input type="hidden" name="codigoCurso" value="<%=codigoCurso%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Nombre:</label>
                            <input class="form-control" type="text" name="txtNombre" placeholder="Ej: Examen Parcial" autofocus required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Peso (%):</label>
                            <input class="form-control" type="number" step="0.01" min="0" max="100" name="txtPeso" placeholder="30.00" required>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Crear Evaluación"/>
                            <a class="btn btn-secondary" href="evaluacionMan.jsp?codigoCurso=<%=codigoCurso%>">Cancelar</a>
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