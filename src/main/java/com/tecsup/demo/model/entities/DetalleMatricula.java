package com.tecsup.demo.model.entities;

import java.io.Serializable;

public class DetalleMatricula implements Serializable {
    private int codigo;
    private int codigoMatricula;
    private String codigoCurso;
    private String estado;

    // Campos adicionales para joins
    private String nombreCurso;
    private int creditosCurso;

    public DetalleMatricula() {}

    public DetalleMatricula(int codigo, int codigoMatricula, String codigoCurso, String estado) {
        this.codigo = codigo;
        this.codigoMatricula = codigoMatricula;
        this.codigoCurso = codigoCurso;
        this.estado = estado;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public int getCodigoMatricula() { return codigoMatricula; }
    public void setCodigoMatricula(int codigoMatricula) { this.codigoMatricula = codigoMatricula; }

    public String getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }

    public int getCreditosCurso() { return creditosCurso; }
    public void setCreditosCurso(int creditosCurso) { this.creditosCurso = creditosCurso; }

    @Override
    public String toString() {
        return "DetalleMatricula{" +
                "codigo=" + codigo +
                ", codigoMatricula=" + codigoMatricula +
                ", codigoCurso='" + codigoCurso + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}