package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.Evaluacion;
import com.tecsup.demo.services.EvaluacionService;
import com.tecsup.demo.services.impl.EvaluacionServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "EvaluacionController", urlPatterns = {"/evaluacionController"})
public class EvaluacionController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        EvaluacionService servicio = new EvaluacionServiceImpl();

        if (accion == null) {
            response.sendRedirect("evaluacionMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                Evaluacion evaluacion = new Evaluacion();
                evaluacion.setCodigoCurso(request.getParameter("txtCurso"));
                evaluacion.setNombre(request.getParameter("txtNombre"));
                evaluacion.setPeso(Double.parseDouble(request.getParameter("txtPeso")));
                servicio.grabar(evaluacion);
                break;

            case "actualizar":
                Evaluacion evaluacionUpd = new Evaluacion();
                evaluacionUpd.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                evaluacionUpd.setNombre(request.getParameter("txtNombre"));
                evaluacionUpd.setPeso(Double.parseDouble(request.getParameter("txtPeso")));
                servicio.actualizar(evaluacionUpd);
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        String codigoCurso = request.getParameter("codigoCurso");
        if (codigoCurso != null) {
            response.sendRedirect("evaluacionMan.jsp?codigoCurso=" + codigoCurso);
        } else {
            response.sendRedirect("evaluacionMan.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}