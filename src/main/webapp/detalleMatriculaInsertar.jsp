<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.CursoService" %>
<%@ page import="com.tecsup.demo.services.impl.CursoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Curso" %>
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
        int codigoMatricula = Integer.parseInt(request.getParameter("codigoMatricula"));
        CursoService cursoService = new CursoServiceImpl();
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Agregar Curso</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">AGREGAR CURSO A MATRÍCULA</h3>
                </div>
                <div class="card-body">
                    <form action="detalleMatriculaController">
                        <input type="hidden" name="txtMatricula" value="<%=codigoMatricula%>">
                        <input type="hidden" name="codigoMatricula" value="<%=codigoMatricula%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Curso:</label>
                            <select class="form-control" name="txtCurso" required>
                                <option value="">Seleccione un curso...</option>
                                <% for (Curso curso : cursoService.listar()) { %>
                                <option value="<%=curso.getCodigo()%>"><%=curso.getNombre()%> (<%=curso.getCreditos()%> créditos)</option>
                                <% } %>
                            </select>
                        </div>
                        <input name="accion" type="hidden" value="insertar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Agregar Curso"/>
                            <a class="btn btn-secondary" href="detalleMatriculaMan.jsp?codigoMatricula=<%=codigoMatricula%>">Cancelar</a>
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