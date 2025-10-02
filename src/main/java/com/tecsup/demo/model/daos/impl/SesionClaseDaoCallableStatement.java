package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.SesionClaseDao;
import com.tecsup.demo.model.entities.SesionClase;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SesionClaseDaoCallableStatement implements SesionClaseDao {

    @Override
    public void create(SesionClase sesion) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_sesion(?, ?, ?, ?)}")) {
            cst.setString(1, sesion.getCodigoCurso());
            cst.setInt(2, sesion.getCodigoPeriodo());
            cst.setDate(3, new java.sql.Date(sesion.getFecha().getTime()));
            cst.setString(4, sesion.getTema());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public SesionClase find(Integer id) {
        SesionClase sesion = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT * FROM sesion_clase WHERE intSesCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                sesion = new SesionClase();
                sesion.setCodigo(rs.getInt("intSesCodigo"));
                sesion.setCodigoCurso(rs.getString("chrCurCodigo"));
                sesion.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                sesion.setFecha(rs.getDate("dtmSesFecha"));
                sesion.setTema(rs.getString("vchSesTema"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return sesion;
    }

    @Override
    public List<SesionClase> findAll() {
        List<SesionClase> sesiones = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("SELECT * FROM sesion_clase")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                SesionClase sesion = new SesionClase();
                sesion.setCodigo(rs.getInt("intSesCodigo"));
                sesion.setCodigoCurso(rs.getString("chrCurCodigo"));
                sesion.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                sesion.setFecha(rs.getDate("dtmSesFecha"));
                sesion.setTema(rs.getString("vchSesTema"));
                sesiones.add(sesion);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return sesiones;
    }

    @Override
    public void update(SesionClase sesion) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE sesion_clase SET dtmSesFecha = ?, vchSesTema = ? WHERE intSesCodigo = ?")) {
            cst.setDate(1, new java.sql.Date(sesion.getFecha().getTime()));
            cst.setString(2, sesion.getTema());
            cst.setInt(3, sesion.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "DELETE FROM sesion_clase WHERE intSesCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<SesionClase> findByCursoAndPeriodo(String codigoCurso, int codigoPeriodo) {
        List<SesionClase> sesiones = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT * FROM sesion_clase WHERE chrCurCodigo = ? AND intPerCodigo = ? ORDER BY dtmSesFecha")) {
            cst.setString(1, codigoCurso);
            cst.setInt(2, codigoPeriodo);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                SesionClase sesion = new SesionClase();
                sesion.setCodigo(rs.getInt("intSesCodigo"));
                sesion.setCodigoCurso(rs.getString("chrCurCodigo"));
                sesion.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                sesion.setFecha(rs.getDate("dtmSesFecha"));
                sesion.setTema(rs.getString("vchSesTema"));
                sesiones.add(sesion);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return sesiones;
    }
}