package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.NotaDao;
import com.tecsup.demo.model.entities.Nota;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NotaDaoCallableStatement implements NotaDao {

    @Override
    public void create(Nota nota) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_nota(?, ?, ?)}")) {
            cst.setInt(1, nota.getCodigoDetalle());
            cst.setInt(2, nota.getCodigoEvaluacion());
            cst.setDouble(3, nota.getNota());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public Nota find(Integer id) {
        Nota nota = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT n.*, e.vchEvaNombre, e.decEvaPeso " +
                             "FROM nota n " +
                             "INNER JOIN evaluacion e ON n.intEvaCodigo = e.intEvaCodigo " +
                             "WHERE n.intNotCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                nota = new Nota();
                nota.setCodigo(rs.getInt("intNotCodigo"));
                nota.setCodigoDetalle(rs.getInt("intDetCodigo"));
                nota.setCodigoEvaluacion(rs.getInt("intEvaCodigo"));
                nota.setNota(rs.getDouble("decNotNota"));
                nota.setNombreEvaluacion(rs.getString("vchEvaNombre"));
                nota.setPesoEvaluacion(rs.getDouble("decEvaPeso"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return nota;
    }

    @Override
    public List<Nota> findAll() {
        List<Nota> notas = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT n.*, e.vchEvaNombre, e.decEvaPeso " +
                             "FROM nota n " +
                             "INNER JOIN evaluacion e ON n.intEvaCodigo = e.intEvaCodigo")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Nota nota = new Nota();
                nota.setCodigo(rs.getInt("intNotCodigo"));
                nota.setCodigoDetalle(rs.getInt("intDetCodigo"));
                nota.setCodigoEvaluacion(rs.getInt("intEvaCodigo"));
                nota.setNota(rs.getDouble("decNotNota"));
                nota.setNombreEvaluacion(rs.getString("vchEvaNombre"));
                nota.setPesoEvaluacion(rs.getDouble("decEvaPeso"));
                notas.add(nota);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return notas;
    }

    @Override
    public void update(Nota nota) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE nota SET decNotNota = ? WHERE intNotCodigo = ?")) {
            cst.setDouble(1, nota.getNota());
            cst.setInt(2, nota.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "DELETE FROM nota WHERE intNotCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<Nota> findByDetalle(int codigoDetalle) {
        List<Nota> notas = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_findByDetalle_nota(?)}")) {
            cst.setInt(1, codigoDetalle);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Nota nota = new Nota();
                nota.setCodigo(rs.getInt("intNotCodigo"));
                nota.setCodigoDetalle(rs.getInt("intDetCodigo"));
                nota.setCodigoEvaluacion(rs.getInt("intEvaCodigo"));
                nota.setNota(rs.getDouble("decNotNota"));
                nota.setNombreEvaluacion(rs.getString("vchEvaNombre"));
                nota.setPesoEvaluacion(rs.getDouble("decEvaPeso"));
                notas.add(nota);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return notas;
    }
}