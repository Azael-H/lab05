package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.CursoDao;
import com.tecsup.demo.model.daos.PeriodoAcademicoDao;
import com.tecsup.demo.model.entities.Curso;
import com.tecsup.demo.model.entities.PeriodoAcademico;
import com.tecsup.demo.util.DBConn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoMemory implements CursoDao {
    private List<Curso> listaDeCursos;

    public CursoDaoMemory() {
        listaDeCursos = new ArrayList<>();
        /*listaDeCursos = List.of(
                new Curso("100", "Programmer", 3),
                new Curso("200", "Developer", 4),
                new Curso("300", "Expert", 5)
        );*/
    }

    @Override
    public void create(Curso curso) {listaDeCursos.add(curso);}

    @Override
    public Curso find(String id) {
        for (Curso curso : listaDeCursos) {
            if (curso.getCodigo().equals(id)) {
                return curso;
            }
        }

        return null;
    }

    @Override
    public List<Curso> findAll() {
        return listaDeCursos;
    }

    @Override
    public void update(Curso curso) {
        for (Curso c : listaDeCursos) {
            if (c.getCodigo().equals(curso.getCodigo())) {
                c.setNombre(curso.getNombre());
                c.setCreditos(curso.getCreditos());
            }
        }
    }

    @Override
    public void delete(String id) {
        listaDeCursos.removeIf(curso -> curso.getCodigo().equals(id));
    }

    @Override
    public List<Curso> findByRangeCreditos(int min, int max) {
        List<Curso> cursos = new ArrayList<>();
        listaDeCursos.forEach(curso -> {
            if (curso.getCreditos() >= min && curso.getCreditos() <= max) {
                cursos.add(curso);
            }
        });
        return cursos;
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        List<Curso> cursos = new ArrayList<>();
        listaDeCursos.forEach(curso -> {
            if (curso.getNombre().contains(nombre)) {
                cursos.add(curso);
            }
        });
        return cursos;
    }

    public static class PeriodoAcademicoDaoCallableStatement implements PeriodoAcademicoDao {

        @Override
        public void create(PeriodoAcademico periodo) {
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("{call sp_ins_periodo(?, ?, ?)}")) {
                cst.setString(1, periodo.getNombre());
                cst.setDate(2, new java.sql.Date(periodo.getFechaInicio().getTime()));
                cst.setDate(3, new java.sql.Date(periodo.getFechaFin().getTime()));
                cst.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Error en la inserción: " + e.getMessage());
            }
        }

        @Override
        public PeriodoAcademico find(Integer id) {
            PeriodoAcademico periodo = null;
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("SELECT * FROM periodo_academico WHERE intPerCodigo = ?")) {
                cst.setInt(1, id);
                ResultSet rs = cst.executeQuery();
                if (rs.next()) {
                    periodo = new PeriodoAcademico();
                    periodo.setCodigo(rs.getInt("intPerCodigo"));
                    periodo.setNombre(rs.getString("vchPerNombre"));
                    periodo.setFechaInicio(rs.getDate("dtmPerFechaInicio"));
                    periodo.setFechaFin(rs.getDate("dtmPerFechaFin"));
                    periodo.setEstado(rs.getString("chrPerEstado"));
                }
            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e.getMessage());
            }
            return periodo;
        }

        @Override
        public List<PeriodoAcademico> findAll() {
            List<PeriodoAcademico> periodos = new ArrayList<>();
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("{call sp_findAll_periodo()}")) {
                ResultSet rs = cst.executeQuery();
                while (rs.next()) {
                    PeriodoAcademico periodo = new PeriodoAcademico();
                    periodo.setCodigo(rs.getInt("intPerCodigo"));
                    periodo.setNombre(rs.getString("vchPerNombre"));
                    periodo.setFechaInicio(rs.getDate("dtmPerFechaInicio"));
                    periodo.setFechaFin(rs.getDate("dtmPerFechaFin"));
                    periodo.setEstado(rs.getString("chrPerEstado"));
                    periodos.add(periodo);
                }
            } catch (SQLException e) {
                System.out.println("Error en la consulta: " + e.getMessage());
            }
            return periodos;
        }

        @Override
        public void update(PeriodoAcademico periodo) {
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("{call sp_upd_periodo(?, ?, ?, ?)}")) {
                cst.setInt(1, periodo.getCodigo());
                cst.setString(2, periodo.getNombre());
                cst.setDate(3, new java.sql.Date(periodo.getFechaInicio().getTime()));
                cst.setDate(4, new java.sql.Date(periodo.getFechaFin().getTime()));
                cst.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Error en la actualización: " + e.getMessage());
            }
        }

        @Override
        public void delete(Integer id) {
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("UPDATE periodo_academico SET chrPerEstado = 'I' WHERE intPerCodigo = ?")) {
                cst.setInt(1, id);
                cst.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Error en la eliminación: " + e.getMessage());
            }
        }

        @Override
        public void activar(Integer id) {
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("{call sp_activar_periodo(?)}")) {
                cst.setInt(1, id);
                cst.executeUpdate();
                System.out.println("Periodo activado correctamente: " + id); // DEBUG
            } catch (SQLException e) {
                System.out.println("Error al activar periodo: " + e.getMessage());
            }

        }

        @Override
        public void eliminarFisico(Integer id) throws Exception {
            try (Connection con = DBConn.getConnection();
                 CallableStatement cst = con.prepareCall("{call sp_delete_periodo(?)}")) {
                cst.setInt(1, id);
                cst.executeUpdate();
            } catch (SQLException e) {
                if (e.getMessage().contains("tiene matrículas asociadas")) {
                    throw new Exception("No se puede eliminar: el periodo tiene matrículas asociadas");
                }
                throw new Exception("Error al eliminar periodo: " + e.getMessage());
            }
        }

    }
}
