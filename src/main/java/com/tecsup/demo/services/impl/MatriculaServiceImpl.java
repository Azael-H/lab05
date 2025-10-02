package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.MatriculaDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.Matricula;
import com.tecsup.demo.services.MatriculaService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class MatriculaServiceImpl implements MatriculaService {

    private MatriculaDao dao;

    public MatriculaServiceImpl() {
        dao = DaoFactory.getMatriculaDao(Util.opc);
    }

    @Override
    public void grabar(Matricula matricula) {
        dao.create(matricula);
    }

    @Override
    public Matricula buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<Matricula> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(Matricula matricula) {
        dao.update(matricula);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<Matricula> listarPorAlumno(String codigoAlumno) {
        return dao.findByAlumno(codigoAlumno);
    }

    @Override
    public List<Matricula> listarPorPeriodo(int codigoPeriodo) {
        return dao.findByPeriodo(codigoPeriodo);
    }
}