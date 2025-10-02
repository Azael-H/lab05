package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.PeriodoAcademico;
import com.tecsup.demo.services.PeriodoAcademicoService;
import com.tecsup.demo.services.impl.PeriodoAcademicoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "PeriodoAcademicoController", urlPatterns = {"/periodoController"})
public class PeriodoAcademicoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        PeriodoAcademicoService servicio = new PeriodoAcademicoServiceImpl();

        if (accion == null) {
            response.sendRedirect("periodoMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                try {
                    PeriodoAcademico periodo = new PeriodoAcademico();
                    periodo.setNombre(request.getParameter("txtNombre"));

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date fechaInicio = sdf.parse(request.getParameter("txtFechaInicio"));
                    Date fechaFin = sdf.parse(request.getParameter("txtFechaFin"));

                    periodo.setFechaInicio(fechaInicio);
                    periodo.setFechaFin(fechaFin);

                    servicio.grabar(periodo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "actualizar":
                try {
                    PeriodoAcademico periodo = new PeriodoAcademico();
                    periodo.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                    periodo.setNombre(request.getParameter("txtNombre"));

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date fechaInicio = sdf.parse(request.getParameter("txtFechaInicio"));
                    Date fechaFin = sdf.parse(request.getParameter("txtFechaFin"));

                    periodo.setFechaInicio(fechaInicio);
                    periodo.setFechaFin(fechaFin);

                    servicio.actualizar(periodo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;

            case "eliminar_fisico":
                try {
                    servicio.eliminarFisico(Integer.parseInt(request.getParameter("id")));
                    request.getSession().setAttribute("mensaje", "Periodo eliminado correctamente");
                } catch (Exception e) {
                    request.getSession().setAttribute("error", e.getMessage());
                }
                break;

            case "activar":
                System.out.println("Controller: Acción activar recibida para id: " + request.getParameter("id")); // DEBUG
                servicio.activar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        response.sendRedirect("periodoMan.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}