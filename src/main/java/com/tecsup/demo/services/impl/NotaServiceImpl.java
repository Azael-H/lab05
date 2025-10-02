package com.tecsup.demo.services.impl;

import com.tecsup.demo.model.daos.NotaDao;
import com.tecsup.demo.model.daos.impl.DaoFactory;
import com.tecsup.demo.model.entities.Nota;
import com.tecsup.demo.services.NotaService;
import com.tecsup.demo.util.Util;

import java.util.List;

public class NotaServiceImpl implements NotaService {

    private NotaDao dao;

    public NotaServiceImpl() {
        dao = DaoFactory.getNotaDao(Util.opc);
    }

    @Override
    public void grabar(Nota nota) {
        dao.create(nota);
    }

    @Override
    public Nota buscar(int id) {
        return dao.find(id);
    }

    @Override
    public List<Nota> listar() {
        return dao.findAll();
    }

    @Override
    public void actualizar(Nota nota) {
        dao.update(nota);
    }

    @Override
    public void borrar(int id) {
        dao.delete(id);
    }

    @Override
    public List<Nota> listarPorDetalle(int codigoDetalle) {
        return dao.findByDetalle(codigoDetalle);
    }

    @Override
    public double calcularPromedioPonderado(int codigoDetalle) {
        List<Nota> notas = dao.findByDetalle(codigoDetalle);
        double promedio = 0;
        double pesoTotal = 0;

        for (Nota nota : notas) {
            promedio += nota.getNota() * nota.getPesoEvaluacion();
            pesoTotal += nota.getPesoEvaluacion();
        }

        return pesoTotal > 0 ? promedio / pesoTotal : 0;
    }
}