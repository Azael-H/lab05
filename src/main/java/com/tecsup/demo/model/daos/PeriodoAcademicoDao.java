package com.tecsup.demo.model.daos;

import com.tecsup.demo.model.entities.PeriodoAcademico;

public interface PeriodoAcademicoDao extends EntidadDao<PeriodoAcademico, Integer> {
    void activar(Integer id);
    void eliminarFisico(Integer id) throws Exception;
}