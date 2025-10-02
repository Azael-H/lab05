package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.DetalleMatriculaDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.DetalleMatricula;
import com.tecsup.demo.services.DetalleMatriculaService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class DetalleMatriculaServiceImpl implements DetalleMatriculaService {

    private DetalleMatriculaDao dao;

    public DetalleMatriculaServiceImpl() {
        dao = DaoFactory.getDetalleMatriculaDao(Util.opc);
    }

    @Override
    public void grabar(DetalleMatricula detalle) {
        dao.create(detalle);
    }

    @Override
    public DetalleMatricula buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<DetalleMatricula> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(DetalleMatricula detalle) {
        dao.update(detalle);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<DetalleMatricula> listarPorMatricula(int codigoMatricula) {
        return dao.findByMatricula(codigoMatricula);
    }
}