<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.SesionClaseService" %>
<%@ page import="com.tecsup.demo.services.impl.SesionClaseServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.SesionClase" %>
<%@ page import="java.text.SimpleDateFormat" %>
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

        SesionClaseService servicio = new SesionClaseServiceImpl();
        SesionClase sesion = servicio.buscar(id);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Actualizar Sesión</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="master.jsp" />
<div class="container p-4" style="margin-top:70px;">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <div class="card text-center">
                <div class="card-header">
                    <h3 class="text-uppercase">ACTUALIZAR SESIÓN DE CLASE</h3>
                </div>
                <div class="card-body">
                    <form action="sesionController">
                        <input type="hidden" name="txtCodigo" value="<%=sesion.getCodigo()%>">

                        <div class="input-group mt-2">
                            <label class="input-group-text">Fecha:</label>
                            <input class="form-control" type="date" name="txtFecha" value="<%=sdf.format(sesion.getFecha())%>" required>
                        </div>
                        <div class="input-group mt-2">
                            <label class="input-group-text">Tema:</label>
                            <textarea class="form-control" name="txtTema" rows="3" required><%=sesion.getTema()%></textarea>
                        </div>
                        <input name="accion" type="hidden" value="actualizar"/>
                        <div class="form-group mt-4 d-grid gap-2">
                            <input class="btn btn-success" type="submit" value="Actualizar"/>
                            <a class="btn btn-secondary" href="sesionMan.jsp">Cancelar</a>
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