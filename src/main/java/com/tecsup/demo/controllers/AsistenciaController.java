package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.Asistencia;
import com.tecsup.demo.services.AsistenciaService;
import com.tecsup.demo.services.impl.AsistenciaServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "AsistenciaController", urlPatterns = {"/asistenciaController"})
public class AsistenciaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        AsistenciaService servicio = new AsistenciaServiceImpl();

        if (accion == null) {
            response.sendRedirect("asistenciaMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                Asistencia asistencia = new Asistencia();
                asistencia.setCodigoSesion(Integer.parseInt(request.getParameter("txtSesion")));
                asistencia.setCodigoDetalle(Integer.parseInt(request.getParameter("txtDetalle")));
                asistencia.setEstado(request.getParameter("txtEstado"));
                servicio.grabar(asistencia);
                break;

            case "actualizar":
                Asistencia asistenciaUpd = new Asistencia();
                asistenciaUpd.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                asistenciaUpd.setEstado(request.getParameter("txtEstado"));
                servicio.actualizar(asistenciaUpd);
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        String codigoSesion = request.getParameter("codigoSesion");
        if (codigoSesion != null) {
            response.sendRedirect("asistenciaMan.jsp?codigoSesion=" + codigoSesion);
        } else {
            response.sendRedirect("asistenciaMan.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}