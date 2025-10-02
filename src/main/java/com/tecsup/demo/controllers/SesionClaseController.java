package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.SesionClase;
import com.tecsup.demo.services.SesionClaseService;
import com.tecsup.demo.services.impl.SesionClaseServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "SesionClaseController", urlPatterns = {"/sesionController"})
public class SesionClaseController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        SesionClaseService servicio = new SesionClaseServiceImpl();

        if (accion == null) {
            response.sendRedirect("sesionMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                try {
                    SesionClase sesion = new SesionClase();
                    sesion.setCodigoCurso(request.getParameter("txtCurso"));
                    sesion.setCodigoPeriodo(Integer.parseInt(request.getParameter("txtPeriodo")));

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date fecha = sdf.parse(request.getParameter("txtFecha"));
                    sesion.setFecha(fecha);

                    sesion.setTema(request.getParameter("txtTema"));

                    servicio.grabar(sesion);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "actualizar":
                try {
                    SesionClase sesion = new SesionClase();
                    sesion.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date fecha = sdf.parse(request.getParameter("txtFecha"));
                    sesion.setFecha(fecha);

                    sesion.setTema(request.getParameter("txtTema"));

                    servicio.actualizar(sesion);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        response.sendRedirect("sesionMan.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}