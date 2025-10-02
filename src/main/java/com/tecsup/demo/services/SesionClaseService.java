package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.SesionClase;
import java.util.List;

public interface SesionClaseService {
    void grabar(SesionClase sesion);
    SesionClase buscar(int id);
    List<SesionClase> listar();
    void actualizar(SesionClase sesion);
    void borrar(int id);
    List<SesionClase> listarPorCursoYPeriodo(String codigoCurso, int codigoPeriodo);
}