<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<nav class="navbar bg-primary navbar-expand-lg fixed-top">
    <div class="container-fluid">
        <a class="navbar-brand link-warning fs-3" href="principal.jsp">Sistema Académico</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarScroll"
                aria-controls="navbarScroll" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarScroll">
            <ul class="navbar-nav mx-auto my-2 my-lg-0 navbar-nav-scroll" style="--bs-scroll-height: 100px;">
                <li class="nav-item">
                    <a class="nav-link link-light" aria-current="page" href="principal.jsp">Inicio</a>
                </li>

                <!-- Gestión Académica -->
                <li class="nav-item dropdown">
                    <a class="nav-link link-light dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown"
                       aria-expanded="false">
                        Gestión Académica
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="periodoMan.jsp">Periodos Académicos</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="cursoMan.jsp">Cursos (General)</a></li>
                        <li><a class="dropdown-item" href="cursosPorPeriodo.jsp">Cursos por Período</a></li> <!-- NUEVO -->
                        <li><a class="dropdown-item" href="evaluacionMan.jsp">Evaluaciones</a></li>
                    </ul>
                </li>

                <!-- Gestión de Matrículas -->
                <li class="nav-item dropdown">
                    <a class="nav-link link-light dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown"
                       aria-expanded="false">
                        Matrículas
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="matriculaMan.jsp">Gestión de Matrículas</a></li>
                        <li><a class="dropdown-item" href="matriculaInsertar.jsp">Nueva Matrícula</a></li>
                    </ul>
                </li>

                <!-- Gestión de Notas -->
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown"
                       aria-expanded="false">
                        Notas
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="matriculaMan.jsp">Registrar Notas</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="#">Reportes de Notas</a></li>
                    </ul>
                </li>

                <!-- Gestión de Asistencia -->
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown"
                       aria-expanded="false">
                        Asistencia
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="sesionMan.jsp">Sesiones de Clase</a></li>
                        <li><a class="dropdown-item" href="sesionInsertar.jsp">Nueva Sesión</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="#">Reportes de Asistencia</a></li>
                    </ul>
                </li>

                <!-- Gestión Alumnos -->
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle link-light" href="#" role="button" data-bs-toggle="dropdown"
                       aria-expanded="false">
                        Alumnos
                    </a>
                    <ul class="dropdown-menu">
                        <li><a class="dropdown-item" href="#">Gestión de Alumnos</a></li>
                        <li><a class="dropdown-item" href="#">Apoderados</a></li>
                    </ul>
                </li>
            </ul>

            <form class="d-flex" role="search">
                <input class="form-control me-2" type="search" placeholder="Buscar" aria-label="Search">
                <button class="btn btn-outline-light" type="submit">Búsqueda</button>
            </form>
        </div>
    </div>
</nav>