<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.NotaService" %>
<%@ page import="com.tecsup.demo.services.impl.NotaServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.Nota" %>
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
        int codigoDetalle = Integer.parseInt(request.getParameter("codigoDetalle"));

        NotaService servicio = new NotaServiceImpl();
        Nota nota = servicio.buscar(id);
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Actualizar Nota</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">ACTUALIZAR NOTA</h3>
                </div>
                <div class="card-body">
                    <form action="notaController">
                        <input type="hidden" name="txtCodigo" value="<%=nota.getCodigo()%>">
                        <input type="hidden" name="codigoDetalle" value="<%=codigoDetalle%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Evaluación:</label>
                            <input class="form-control" type="text" value="<%=nota.getNombreEvaluacion()%>" readonly>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Nota:</label>
                            <input class="form-control" type="number" step="0.01" min="0" max="20" name="txtNota" value="<%=nota.getNota()%>" required>
                        </div>
                        <input name="accion" type="hidden" value="actualizar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Actualizar Nota"/>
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