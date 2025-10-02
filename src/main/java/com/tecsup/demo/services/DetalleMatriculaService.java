package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.DetalleMatricula;
import java.util.List;

public interface DetalleMatriculaService {
    void grabar(DetalleMatricula detalle);
    DetalleMatricula buscar(int id);
    List<DetalleMatricula> listar();
    void actualizar(DetalleMatricula detalle);
    void borrar(int id);
    List<DetalleMatricula> listarPorMatricula(int codigoMatricula);
}