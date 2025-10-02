<%@ page import="com.tecsup.demo.model.entities.Administrador" %>
<%@ page import="com.tecsup.demo.services.PeriodoAcademicoService" %>
<%@ page import="com.tecsup.demo.services.impl.PeriodoAcademicoServiceImpl" %>
<%@ page import="com.tecsup.demo.services.CursoService" %>
<%@ page import="com.tecsup.demo.services.impl.CursoServiceImpl" %>
<%@ page import="com.tecsup.demo.model.entities.PeriodoAcademico" %>
<%@ page import="com.tecsup.demo.model.entities.Curso" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<%
    HttpSession misesion = request.getSession();
    if(misesion.getAttribute("eladministrador")==null){
        response.sendRedirect("error.jsp");
    }else{
        Administrador adm = (Administrador)misesion.getAttribute("eladministrador");
        String nombre = adm.getNombres() + " " + adm.getApellidos();

        PeriodoAcademicoService periodoService = new PeriodoAcademicoServiceImpl();
        CursoService cursoService = new CursoServiceImpl();

        String periodoSeleccionado = request.getParameter("periodo");
        PeriodoAcademico periodo = null;
        if (periodoSeleccionado != null) {
            periodo = periodoService.buscar(Integer.parseInt(periodoSeleccionado));
        }
%>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Cursos por Período - <%=nombre %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<jsp:include page="master.jsp" />

<div class="container" style="margin-top:70px;">
    <div class="row mt-5">
        <h1>Gestión de Cursos por Período Académico</h1>

        <!-- Selector de Período -->
        <div class="col-md-6 mx-auto mb-4">
            <div class="card">
                <div class="card-header">
                    <h5><i class="fa-solid fa-calendar"></i> Seleccionar Período Académico</h5>
                </div>
                <div class="card-body">
                    <form method="GET">
                        <div class="input-group">
                            <label class="input-group-text">Período:</label>
                            <select class="form-control" name="periodo" required>
                                <option value="">Seleccione un período...</option>
                                <% for (PeriodoAcademico p : periodoService.listar()) { %>
                                <option value="<%=p.getCodigo()%>"
                                        <%=(periodoSeleccionado != null && periodoSeleccionado.equals(String.valueOf(p.getCodigo()))) ? "selected" : ""%>>
                                    <%=p.getNombre()%> (<%=p.getEstado().equals("A") ? "Activo" : "Inactivo"%>)
                                </option>
                                <% } %>
                            </select>
                            <button class="btn btn-primary" type="submit">
                                <i class="fa-solid fa-search"></i> Ver Cursos
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- Lista de Cursos del Período Seleccionado -->
        <% if (periodo != null) { %>
        <div class="col-12">
            <h3><i class="fa-solid fa-book"></i> Cursos del Período: <%=periodo.getNombre()%></h3>
            <div style="padding: 10px;">
                <a class="btn btn-success" href="asignarCursoPeriodo.jsp?periodo=<%=periodo.getCodigo()%>">
                    <i class="fa-solid fa-plus"></i> Asignar Curso al Período
                </a>
            </div>

            <table class="table table-striped table-hover">
                <thead class="table-dark">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOMBRE DEL CURSO</th>
                    <th>CRÉDITOS</th>
                    <th>EVALUACIONES</th>
                    <th>ACCIONES</th>
                </tr>
                </thead>
                <tbody>
                <%-- TODO: Aquí listaremos los cursos del período seleccionado --%>
                <%-- Por ahora mostramos todos los cursos como ejemplo --%>
                <% for (Curso curso : cursoService.listar()) { %>
                <tr>
                    <td><span class="badge bg-primary"><%=curso.getCodigo()%></span></td>
                    <td><strong><%=curso.getNombre()%></strong></td>
                    <td><%=curso.getCreditos()%></td>
                    <td>
                        <a class="btn btn-info btn-sm" href="evaluacionMan.jsp?codigoCurso=<%=curso.getCodigo()%>">
                            <i class="fa-solid fa-list-check"></i> Ver/Gestionar
                        </a>
                    </td>
                    <td>
                        <a class="btn btn-warning btn-sm" href="cursoActualizar.jsp?id=<%=curso.getCodigo()%>">
                            <i class="fa-solid fa-pencil"></i> Editar
                        </a>
                        <a class="btn btn-danger btn-sm" href="#" onclick="desasignarCurso(<%=curso.getCodigo()%>, <%=periodo.getCodigo()%>)">
                            <i class="fa-solid fa-unlink"></i> Desasignar
                        </a>
                    </td>
                </tr>
                <% } %>
                </tbody>
            </table>
        </div>
        <% } %>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    function desasignarCurso(curso, periodo) {
        if(confirm('¿Desea desasignar este curso del período?')) {
            // TODO: Implementar desasignación
            alert('Funcionalidad en desarrollo');
        }
    }
</script>
</body>
<% } %>
</html>