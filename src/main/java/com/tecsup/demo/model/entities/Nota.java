package com.tecsup.demo.model.entities;

import java.io.Serializable;

public class Nota implements Serializable {
    private int codigo;
    private int codigoDetalle;
    private int codigoEvaluacion;
    private double nota;

    // Campos adicionales para joins
    private String nombreEvaluacion;
    private double pesoEvaluacion;

    public Nota() {}

    public Nota(int codigo, int codigoDetalle, int codigoEvaluacion, double nota) {
        this.codigo = codigo;
        this.codigoDetalle = codigoDetalle;
        this.codigoEvaluacion = codigoEvaluacion;
        this.nota = nota;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public int getCodigoDetalle() { return codigoDetalle; }
    public void setCodigoDetalle(int codigoDetalle) { this.codigoDetalle = codigoDetalle; }

    public int getCodigoEvaluacion() { return codigoEvaluacion; }
    public void setCodigoEvaluacion(int codigoEvaluacion) { this.codigoEvaluacion = codigoEvaluacion; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public String getNombreEvaluacion() { return nombreEvaluacion; }
    public void setNombreEvaluacion(String nombreEvaluacion) { this.nombreEvaluacion = nombreEvaluacion; }

    public double getPesoEvaluacion() { return pesoEvaluacion; }
    public void setPesoEvaluacion(double pesoEvaluacion) { this.pesoEvaluacion = pesoEvaluacion; }

    @Override
    public String toString() {
        return "Nota{" +
                "codigo=" + codigo +
                ", codigoDetalle=" + codigoDetalle +
                ", codigoEvaluacion=" + codigoEvaluacion +
                ", nota=" + nota +
                '}';
    }
}