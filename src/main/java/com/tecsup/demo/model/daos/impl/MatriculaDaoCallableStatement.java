package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.MatriculaDao;
import com.tecsup.demo.model.entities.Matricula;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDaoCallableStatement implements MatriculaDao {

    @Override
    public void create(Matricula matricula) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_ins_matricula(?, ?, ?)}")) {
            cst.setString(1, matricula.getCodigoAlumno());
            cst.setInt(2, matricula.getCodigoPeriodo());
            cst.setDate(3, new java.sql.Date(matricula.getFecha().getTime()));
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la inserción: " + e.getMessage());
        }
    }

    @Override
    public Matricula find(Integer id) {
        Matricula matricula = null;
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT m.*, a.vchAluNombres, a.vchAluApellidos, p.vchPerNombre " +
                             "FROM matricula m " +
                             "INNER JOIN alumno a ON m.chrAluCodigo = a.chrAluCodigo " +
                             "INNER JOIN periodo_academico p ON m.intPerCodigo = p.intPerCodigo " +
                             "WHERE m.intMatCodigo = ?")) {
            cst.setInt(1, id);
            ResultSet rs = cst.executeQuery();
            if (rs.next()) {
                matricula = new Matricula();
                matricula.setCodigo(rs.getInt("intMatCodigo"));
                matricula.setCodigoAlumno(rs.getString("chrAluCodigo"));
                matricula.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                matricula.setFecha(rs.getDate("dtmMatFecha"));
                matricula.setEstado(rs.getString("chrMatEstado"));
                matricula.setNombresAlumno(rs.getString("vchAluNombres"));
                matricula.setApellidosAlumno(rs.getString("vchAluApellidos"));
                matricula.setNombrePeriodo(rs.getString("vchPerNombre"));
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return matricula;
    }

    @Override
    public List<Matricula> findAll() {
        List<Matricula> matriculas = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall("{call sp_findAll_matricula()}")) {
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Matricula matricula = new Matricula();
                matricula.setCodigo(rs.getInt("intMatCodigo"));
                matricula.setCodigoAlumno(rs.getString("chrAluCodigo"));
                matricula.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                matricula.setFecha(rs.getDate("dtmMatFecha"));
                matricula.setEstado(rs.getString("chrMatEstado"));
                matricula.setNombresAlumno(rs.getString("vchAluNombres"));
                matricula.setApellidosAlumno(rs.getString("vchAluApellidos"));
                matricula.setNombrePeriodo(rs.getString("vchPerNombre"));
                matriculas.add(matricula);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return matriculas;
    }

    @Override
    public void update(Matricula matricula) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE matricula SET chrMatEstado = ? WHERE intMatCodigo = ?")) {
            cst.setString(1, matricula.getEstado());
            cst.setInt(2, matricula.getCodigo());
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la actualización: " + e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "UPDATE matricula SET chrMatEstado = 'retirado' WHERE intMatCodigo = ?")) {
            cst.setInt(1, id);
            cst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la eliminación: " + e.getMessage());
        }
    }

    @Override
    public List<Matricula> findByAlumno(String codigoAlumno) {
        List<Matricula> matriculas = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT m.*, a.vchAluNombres, a.vchAluApellidos, p.vchPerNombre " +
                             "FROM matricula m " +
                             "INNER JOIN alumno a ON m.chrAluCodigo = a.chrAluCodigo " +
                             "INNER JOIN periodo_academico p ON m.intPerCodigo = p.intPerCodigo " +
                             "WHERE m.chrAluCodigo = ?")) {
            cst.setString(1, codigoAlumno);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Matricula matricula = new Matricula();
                matricula.setCodigo(rs.getInt("intMatCodigo"));
                matricula.setCodigoAlumno(rs.getString("chrAluCodigo"));
                matricula.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                matricula.setFecha(rs.getDate("dtmMatFecha"));
                matricula.setEstado(rs.getString("chrMatEstado"));
                matricula.setNombresAlumno(rs.getString("vchAluNombres"));
                matricula.setApellidosAlumno(rs.getString("vchAluApellidos"));
                matricula.setNombrePeriodo(rs.getString("vchPerNombre"));
                matriculas.add(matricula);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return matriculas;
    }

    @Override
    public List<Matricula> findByPeriodo(int codigoPeriodo) {
        List<Matricula> matriculas = new ArrayList<>();
        try (Connection con = DBConn.getConnection();
             CallableStatement cst = con.prepareCall(
                     "SELECT m.*, a.vchAluNombres, a.vchAluApellidos, p.vchPerNombre " +
                             "FROM matricula m " +
                             "INNER JOIN alumno a ON m.chrAluCodigo = a.chrAluCodigo " +
                             "INNER JOIN periodo_academico p ON m.intPerCodigo = p.intPerCodigo " +
                             "WHERE m.intPerCodigo = ?")) {
            cst.setInt(1, codigoPeriodo);
            ResultSet rs = cst.executeQuery();
            while (rs.next()) {
                Matricula matricula = new Matricula();
                matricula.setCodigo(rs.getInt("intMatCodigo"));
                matricula.setCodigoAlumno(rs.getString("chrAluCodigo"));
                matricula.setCodigoPeriodo(rs.getInt("intPerCodigo"));
                matricula.setFecha(rs.getDate("dtmMatFecha"));
                matricula.setEstado(rs.getString("chrMatEstado"));
                matricula.setNombresAlumno(rs.getString("vchAluNombres"));
                matricula.setApellidosAlumno(rs.getString("vchAluApellidos"));
                matricula.setNombrePeriodo(rs.getString("vchPerNombre"));
                matriculas.add(matricula);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta: " + e.getMessage());
        }
        return matriculas;
    }
}