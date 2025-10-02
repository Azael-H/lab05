package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.Curso;
import java.util.List;

public interface CursoPeriodoService {
    List<Curso> listarCursosPorPeriodo(int codigoPeriodo);
    List<Curso> listarCursosDisponibles(int codigoPeriodo);
    void asignarCurso(String codigoCurso, int codigoPeriodo);
    void desasignarCurso(String codigoCurso, int codigoPeriodo);
}