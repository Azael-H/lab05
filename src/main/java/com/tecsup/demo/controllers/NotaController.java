package com.tecsup.demo.controllers;

import com.tecsup.demo.model.entities.Nota;
import com.tecsup.demo.services.NotaService;
import com.tecsup.demo.services.impl.NotaServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "NotaController", urlPatterns = {"/notaController"})
public class NotaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        NotaService servicio = new NotaServiceImpl();

        if (accion == null) {
            response.sendRedirect("notaMan.jsp");
            return;
        }

        switch (accion) {
            case "insertar":
                Nota nota = new Nota();
                nota.setCodigoDetalle(Integer.parseInt(request.getParameter("txtDetalle")));
                nota.setCodigoEvaluacion(Integer.parseInt(request.getParameter("txtEvaluacion")));
                nota.setNota(Double.parseDouble(request.getParameter("txtNota")));
                servicio.grabar(nota);
                break;

            case "actualizar":
                Nota notaUpd = new Nota();
                notaUpd.setCodigo(Integer.parseInt(request.getParameter("txtCodigo")));
                notaUpd.setNota(Double.parseDouble(request.getParameter("txtNota")));
                servicio.actualizar(notaUpd);
                break;

            case "eliminar":
                servicio.borrar(Integer.parseInt(request.getParameter("id")));
                break;
        }

        String codigoDetalle = request.getParameter("codigoDetalle");
        if (codigoDetalle != null) {
            response.sendRedirect("notaMan.jsp?codigoDetalle=" + codigoDetalle);
        } else {
            response.sendRedirect("notaMan.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}