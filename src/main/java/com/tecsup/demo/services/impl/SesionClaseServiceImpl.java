package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.SesionClaseDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.SesionClase;
import com.tecsup.demo.services.SesionClaseService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class SesionClaseServiceImpl implements SesionClaseService {

    private SesionClaseDao dao;

    public SesionClaseServiceImpl() {
        dao = DaoFactory.getSesionClaseDao(Util.opc);
    }

    @Override
    public void grabar(SesionClase sesion) {
        dao.create(sesion);
    }

    @Override
    public SesionClase buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<SesionClase> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(SesionClase sesion) {
        dao.update(sesion);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<SesionClase> listarPorCursoYPeriodo(String codigoCurso, int codigoPeriodo) {
        return dao.findByCursoAndPeriodo(codigoCurso, codigoPeriodo);
    }
}