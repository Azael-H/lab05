package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.EvaluacionDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.Evaluacion;
import com.tecsup.demo.services.EvaluacionService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class EvaluacionServiceImpl implements EvaluacionService {

    private EvaluacionDao dao;

    public EvaluacionServiceImpl() {
        dao = DaoFactory.getEvaluacionDao(Util.opc);
    }

    @Override
    public void grabar(Evaluacion evaluacion) {
        dao.create(evaluacion);
    }

    @Override
    public Evaluacion buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<Evaluacion> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(Evaluacion evaluacion) {
        dao.update(evaluacion);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<Evaluacion> listarPorCurso(String codigoCurso) {
        return dao.findByCurso(codigoCurso);
    }
}