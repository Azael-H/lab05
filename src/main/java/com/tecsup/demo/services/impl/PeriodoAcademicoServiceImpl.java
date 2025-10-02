package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.PeriodoAcademicoDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.PeriodoAcademico;
import com.tecsup.demo.services.PeriodoAcademicoService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class PeriodoAcademicoServiceImpl implements PeriodoAcademicoService {

    private PeriodoAcademicoDao dao;

    public PeriodoAcademicoServiceImpl() {
        dao = DaoFactory.getPeriodoAcademicoDao(Util.opc);
    }

    @Override
    public void grabar(PeriodoAcademico periodo) {
        dao.create(periodo);
    }

    @Override
    public PeriodoAcademico buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<PeriodoAcademico> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(PeriodoAcademico periodo) {
        dao.update(periodo);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public void activar(int id) {
        dao.activar(id);
    }

    @Override
    public void eliminarFisico(int id) throws Exception {
        dao.eliminarFisico(id);
    }
}