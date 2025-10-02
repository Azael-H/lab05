package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.Evaluacion;
import java.util.List;

public interface EvaluacionService {
    void grabar(Evaluacion evaluacion);
    Evaluacion buscar(int id);
    List<Evaluacion> listar();
    void actualizar(Evaluacion evaluacion);
    void borrar(int id);
    List<Evaluacion> listarPorCurso(String codigoCurso);
}