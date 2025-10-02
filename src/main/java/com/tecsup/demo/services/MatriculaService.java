package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.Matricula;
import java.util.List;

public interface MatriculaService {
    void grabar(Matricula matricula);
    Matricula buscar(int id);
    List<Matricula> listar();
    void actualizar(Matricula matricula);
    void borrar(int id);
    List<Matricula> listarPorAlumno(String codigoAlumno);
    List<Matricula> listarPorPeriodo(int codigoPeriodo);
}