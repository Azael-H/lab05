package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.Nota;
import java.util.List;

public interface NotaService {
    void grabar(Nota nota);
    Nota buscar(int id);
    List<Nota> listar();
    void actualizar(Nota nota);
    void borrar(int id);
    List<Nota> listarPorDetalle(int codigoDetalle);
    double calcularPromedioPonderado(int codigoDetalle);
}