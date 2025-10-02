package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.PeriodoAcademico;
import java.util.List;

public interface PeriodoAcademicoService {
    void grabar(PeriodoAcademico periodo);
    PeriodoAcademico buscar(int id);
    List<PeriodoAcademico> listar();
    void actualizar(PeriodoAcademico periodo);
    void borrar(int id);
    void activar(int id);
    void eliminarFisico(int id) throws Exception;
}