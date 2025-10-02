package com.tecsup.demo.model.daos.impl;

import com.tecsup.demo.model.daos.*;
import com.tecsup.demo.util.Tipo;

public class DaoFactory {

    public static AdministradorDao getAdministradorDao(Tipo tipo) {
        switch (tipo) {
            case MEM:
                return new AdministradorDaoMemory();
            case PST:
                return new AdministradorDaoPreparedStatement();
            case CST:
                return new AdministradorDaoCallableStatement();
            default:
                return null;
        }
    }

    public static CursoDao getCursoDao(Tipo tipo) {
        switch (tipo) {
            case MEM:
                return new CursoDaoMemory();
            case PST:
                return new CursoDaoPreparedStatement();
            case CST:
                return new CursoDaoCallableStatement();
            default:
                return null;
        }
    }

    // NUEVOS MÉTODOS
    public static PeriodoAcademicoDao getPeriodoAcademicoDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new PeriodoAcademicoDaoCallableStatement();
            default:
                return null;
        }
    }

    public static MatriculaDao getMatriculaDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new MatriculaDaoCallableStatement();
            default:
                return null;
        }
    }

    public static DetalleMatriculaDao getDetalleMatriculaDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new DetalleMatriculaDaoCallableStatement();
            default:
                return null;
        }
    }

    public static EvaluacionDao getEvaluacionDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new EvaluacionDaoCallableStatement();
            default:
                return null;
        }
    }

    public static NotaDao getNotaDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new NotaDaoCallableStatement();
            default:
                return null;
        }
    }

    public static SesionClaseDao getSesionClaseDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new SesionClaseDaoCallableStatement();
            default:
                return null;
        }
    }

    public static AsistenciaDao getAsistenciaDao(Tipo tipo) {
        switch (tipo) {
            case CST:
                return new AsistenciaDaoCallableStatement();
            default:
                return null;
        }
    }
}