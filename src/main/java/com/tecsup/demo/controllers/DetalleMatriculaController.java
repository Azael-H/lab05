package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.DetalleMatricula;
import com.tecsup.demo.services.DetalleMatriculaService;
import com.tecsup.demo.services.impl.DetalleMatriculaServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "DetalleMatriculaController", urlPatterns = {"/detalleMatriculaController"})
public class DetalleMatriculaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        DetalleMatriculaService servicio = new DetalleMatriculaServiceImpl();

        if (accion == null) {
            response.sendRedirect("detalleMatriculaMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setCodigoMatricula(Integer.parseInt(request.getParameter("txtMatricula")));
                detalle.setCodigoCurso(request.getParameter("txtCurso"));
                servicio.grabar(detalle);
                break;

            case "actualizar":
                DetalleMatricula detalleUpd = new DetalleMatricula();
                detalleUpd.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                detalleUpd.setEstado(request.getParameter("txtEstado"));
                servicio.actualizar(detalleUpd);
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        // Redirigir con el código de matrícula
        String codigoMatricula = request.getParameter("codigoMatricula");
        if (codigoMatricula != null) {
            response.sendRedirect("detalleMatriculaMan.jsp?codigoMatricula=" + codigoMatricula);
        } else {
            response.sendRedirect("matriculaMan.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}