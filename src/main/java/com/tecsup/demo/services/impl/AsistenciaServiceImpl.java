package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.AsistenciaDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.Asistencia;
import com.tecsup.demo.services.AsistenciaService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class AsistenciaServiceImpl implements AsistenciaService {

    private AsistenciaDao dao;

    public AsistenciaServiceImpl() {
        dao = DaoFactory.getAsistenciaDao(Util.opc);
    }

    @Override
    public void grabar(Asistencia asistencia) {
        dao.create(asistencia);
    }

    @Override
    public Asistencia buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<Asistencia> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(Asistencia asistencia) {
        dao.update(asistencia);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<Asistencia> listarPorSesion(int codigoSesion) {
        return dao.findBySesion(codigoSesion);
    }
}