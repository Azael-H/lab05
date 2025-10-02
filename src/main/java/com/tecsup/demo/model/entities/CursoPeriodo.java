package com.tecsup.demo.model.entities;

import java.io.Serializable;

public class CursoPeriodo implements Serializable {
    private int codigo;
    private String codigoCurso;
    private int codigoPeriodo;
    private String estado;

    // Campos adicionales para joins
    private String nombreCurso;
    private int creditosCurso;
    private String nombrePeriodo;

    public CursoPeriodo() {}

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }

    public int getCodigoPeriodo() { return codigoPeriodo; }
    public void setCodigoPeriodo(int codigoPeriodo) { this.codigoPeriodo = codigoPeriodo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }

    public int getCreditosCurso() { return creditosCurso; }
    public void setCreditosCurso(int creditosCurso) { this.creditosCurso = creditosCurso; }

    public String getNombrePeriodo() { return nombrePeriodo; }
    public void setNombrePeriodo(String nombrePeriodo) { this.nombrePeriodo = nombrePeriodo; }
}