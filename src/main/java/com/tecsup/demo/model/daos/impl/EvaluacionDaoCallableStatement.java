package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.EvaluacionDao;
import com.tecsup.demo.model.entities.Evaluacion;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EvaluacionDaoCallableStatement implements EvaluacionDao {

    @Override
    public void create(Evaluacion evaluacion) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_evaluacion(?, ?, ?)}")) {
            cst.setString(1, evaluacion.getCodigoCurso());
            cst.setString(2, evaluacion.getNombre());
            cst.setDouble(3, evaluacion.getPeso());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public Evaluacion find(Integer id) {
        Evaluacion evaluacion = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT * FROM evaluacion WHERE intEvaCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                evaluacion = new Evaluacion();
                evaluacion.setCodigo(rs.getInt("intEvaCodigo"));
                evaluacion.setCodigoCurso(rs.getString("chrCurCodigo"));
                evaluacion.setNombre(rs.getString("vchEvaNombre"));
                evaluacion.setPeso(rs.getDouble("decEvaPeso"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return evaluacion;
    }

    @Override
    public List<Evaluacion> findAll() {
        List<Evaluacion> evaluaciones = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("SELECT * FROM evaluacion")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Evaluacion evaluacion = new Evaluacion();
                evaluacion.setCodigo(rs.getInt("intEvaCodigo"));
                evaluacion.setCodigoCurso(rs.getString("chrCurCodigo"));
                evaluacion.setNombre(rs.getString("vchEvaNombre"));
                evaluacion.setPeso(rs.getDouble("decEvaPeso"));
                evaluaciones.add(evaluacion);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return evaluaciones;
    }

    @Override
    public void update(Evaluacion evaluacion) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE evaluacion SET vchEvaNombre = ?, decEvaPeso = ? WHERE intEvaCodigo = ?")) {
            cst.setString(1, evaluacion.getNombre());
            cst.setDouble(2, evaluacion.getPeso());
            cst.setInt(3, evaluacion.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "DELETE FROM evaluacion WHERE intEvaCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<Evaluacion> findByCurso(String codigoCurso) {
        List<Evaluacion> evaluaciones = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_findByCurso_evaluacion(?)}")) {
            cst.setString(1, codigoCurso);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Evaluacion evaluacion = new Evaluacion();
                evaluacion.setCodigo(rs.getInt("intEvaCodigo"));
                evaluacion.setCodigoCurso(rs.getString("chrCurCodigo"));
                evaluacion.setNombre(rs.getString("vchEvaNombre"));
                evaluacion.setPeso(rs.getDouble("decEvaPeso"));
                evaluaciones.add(evaluacion);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return evaluaciones;
    }
}