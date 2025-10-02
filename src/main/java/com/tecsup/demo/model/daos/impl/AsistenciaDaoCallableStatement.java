package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.AsistenciaDao;
import com.tecsup.demo.model.entities.Asistencia;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaDaoCallableStatement implements AsistenciaDao {

    @Override
    public void create(Asistencia asistencia) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_asistencia(?, ?, ?)}")) {
            cst.setInt(1, asistencia.getCodigoSesion());
            cst.setInt(2, asistencia.getCodigoDetalle());
            cst.setString(3, asistencia.getEstado());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public Asistencia find(Integer id) {
        Asistencia asistencia = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT a.*, dm.intMatCodigo, al.vchAluNombres, al.vchAluApellidos " +
                             "FROM asistencia a " +
                             "INNER JOIN detalle_matricula dm ON a.intDetCodigo = dm.intDetCodigo " +
                             "INNER JOIN matricula m ON dm.intMatCodigo = m.intMatCodigo " +
                             "INNER JOIN alumno al ON m.chrAluCodigo = al.chrAluCodigo " +
                             "WHERE a.intAsiCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                asistencia = new Asistencia();
                asistencia.setCodigo(rs.getInt("intAsiCodigo"));
                asistencia.setCodigoSesion(rs.getInt("intSesCodigo"));
                asistencia.setCodigoDetalle(rs.getInt("intDetCodigo"));
                asistencia.setEstado(rs.getString("chrAsiEstado"));
                asistencia.setCodigoMatricula(rs.getInt("intMatCodigo"));
                asistencia.setNombresAlumno(rs.getString("vchAluNombres"));
                asistencia.setApellidosAlumno(rs.getString("vchAluApellidos"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return asistencia;
    }

    @Override
    public List<Asistencia> findAll() {
        List<Asistencia> asistencias = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT a.*, dm.intMatCodigo, al.vchAluNombres, al.vchAluApellidos " +
                             "FROM asistencia a " +
                             "INNER JOIN detalle_matricula dm ON a.intDetCodigo = dm.intDetCodigo " +
                             "INNER JOIN matricula m ON dm.intMatCodigo = m.intMatCodigo " +
                             "INNER JOIN alumno al ON m.chrAluCodigo = al.chrAluCodigo")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Asistencia asistencia = new Asistencia();
                asistencia.setCodigo(rs.getInt("intAsiCodigo"));
                asistencia.setCodigoSesion(rs.getInt("intSesCodigo"));
                asistencia.setCodigoDetalle(rs.getInt("intDetCodigo"));
                asistencia.setEstado(rs.getString("chrAsiEstado"));
                asistencia.setCodigoMatricula(rs.getInt("intMatCodigo"));
                asistencia.setNombresAlumno(rs.getString("vchAluNombres"));
                asistencia.setApellidosAlumno(rs.getString("vchAluApellidos"));
                asistencias.add(asistencia);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return asistencias;
    }

    @Override
    public void update(Asistencia asistencia) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE asistencia SET chrAsiEstado = ? WHERE intAsiCodigo = ?")) {
            cst.setString(1, asistencia.getEstado());
            cst.setInt(2, asistencia.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "DELETE FROM asistencia WHERE intAsiCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<Asistencia> findBySesion(int codigoSesion) {
        List<Asistencia> asistencias = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_findBySesion_asistencia(?)}")) {
            cst.setInt(1, codigoSesion);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Asistencia asistencia = new Asistencia();
                asistencia.setCodigo(rs.getInt("intAsiCodigo"));
                asistencia.setCodigoSesion(rs.getInt("intSesCodigo"));
                asistencia.setCodigoDetalle(rs.getInt("intDetCodigo"));
                asistencia.setEstado(rs.getString("chrAsiEstado"));
                asistencia.setCodigoMatricula(rs.getInt("intMatCodigo"));
                asistencia.setNombresAlumno(rs.getString("vchAluNombres"));
                asistencia.setApellidosAlumno(rs.getString("vchAluApellidos"));
                asistencias.add(asistencia);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return asistencias;
    }
}