package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.Matricula;
import com.tecsup.demo.services.MatriculaService;
import com.tecsup.demo.services.impl.MatriculaServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet(name = "MatriculaController", urlPatterns = {"/matriculaController"})
public class MatriculaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        MatriculaService servicio = new MatriculaServiceImpl();

        if (accion == null) {
            response.sendRedirect("matriculaMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                try {
                    Matricula matricula = new Matricula();
                    matricula.setCodigoAlumno(request.getParameter("txtAlumno"));
                    matricula.setCodigoPeriodo(Integer.parseInt(request.getParameter("txtPeriodo")));

                    String fechaStr = request.getParameter("txtFecha");
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date fecha = sdf.parse(fechaStr);
                    matricula.setFecha(fecha);

                    servicio.grabar(matricula);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "actualizar":
                try {
                    Matricula matricula = new Matricula();
                    matricula.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                    matricula.setEstado(request.getParameter("txtEstado"));
                    servicio.actualizar(matricula);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        response.sendRedirect("matriculaMan.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}