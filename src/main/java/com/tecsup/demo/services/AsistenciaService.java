package com.tecsup.demo.services;

import com.tecsup.demo.model.entities.Asistencia;
import java.util.List;

public interface AsistenciaService {
    void grabar(Asistencia asistencia);
    Asistencia buscar(int id);
    List<Asistencia> listar();
    void actualizar(Asistencia asistencia);
    void borrar(int id);
    List<Asistencia> listarPorSesion(int codigoSesion);
}