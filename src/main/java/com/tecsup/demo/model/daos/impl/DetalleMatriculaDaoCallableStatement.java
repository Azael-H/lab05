package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.DetalleMatriculaDao;
import com.tecsup.demo.model.entities.DetalleMatricula;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DetalleMatriculaDaoCallableStatement implements DetalleMatriculaDao {

    @Override
    public void create(DetalleMatricula detalle) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_detalle_matricula(?, ?)}")) {
            cst.setInt(1, detalle.getCodigoMatricula());
            cst.setString(2, detalle.getCodigoCurso());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public DetalleMatricula find(Integer id) {
        DetalleMatricula detalle = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT dm.*, c.vchCurNombre, c.intCurCreditos " +
                             "FROM detalle_matricula dm " +
                             "INNER JOIN curso c ON dm.chrCurCodigo = c.chrCurCodigo " +
                             "WHERE dm.intDetCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                detalle = new DetalleMatricula();
                detalle.setCodigo(rs.getInt("intDetCodigo"));
                detalle.setCodigoMatricula(rs.getInt("intMatCodigo"));
                detalle.setCodigoCurso(rs.getString("chrCurCodigo"));
                detalle.setEstado(rs.getString("chrDetEstado"));
                detalle.setNombreCurso(rs.getString("vchCurNombre"));
                detalle.setCreditosCurso(rs.getInt("intCurCreditos"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return detalle;
    }

    @Override
    public List<DetalleMatricula> findAll() {
        List<DetalleMatricula> detalles = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT dm.*, c.vchCurNombre, c.intCurCreditos " +
                             "FROM detalle_matricula dm " +
                             "INNER JOIN curso c ON dm.chrCurCodigo = c.chrCurCodigo")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setCodigo(rs.getInt("intDetCodigo"));
                detalle.setCodigoMatricula(rs.getInt("intMatCodigo"));
                detalle.setCodigoCurso(rs.getString("chrCurCodigo"));
                detalle.setEstado(rs.getString("chrDetEstado"));
                detalle.setNombreCurso(rs.getString("vchCurNombre"));
                detalle.setCreditosCurso(rs.getInt("intCurCreditos"));
                detalles.add(detalle);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return detalles;
    }

    @Override
    public void update(DetalleMatricula detalle) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE detalle_matricula SET chrDetEstado = ? WHERE intDetCodigo = ?")) {
            cst.setString(1, detalle.getEstado());
            cst.setInt(2, detalle.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE detalle_matricula SET chrDetEstado = 'retirado' WHERE intDetCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<DetalleMatricula> findByMatricula(int codigoMatricula) {
        List<DetalleMatricula> detalles = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_findByMatricula_detalle(?)}")) {
            cst.setInt(1, codigoMatricula);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setCodigo(rs.getInt("intDetCodigo"));
                detalle.setCodigoMatricula(rs.getInt("intMatCodigo"));
                detalle.setCodigoCurso(rs.getString("chrCurCodigo"));
                detalle.setEstado(rs.getString("chrDetEstado"));
                detalle.setNombreCurso(rs.getString("vchCurNombre"));
                detalle.setCreditosCurso(rs.getInt("intCurCreditos"));
                detalles.add(detalle);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return detalles;
    }
}