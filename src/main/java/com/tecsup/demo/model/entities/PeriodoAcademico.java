package com.tecsup.demo.model.entities;

import java.io.Serializable;
import java.util.Date;

public class PeriodoAcademico implements Serializable {
    private int codigo;
    private String nombre;
    private Date fechaInicio;
    private Date fechaFin;
    private String estado;

    public PeriodoAcademico() {}

    public PeriodoAcademico(int codigo, String nombre, Date fechaInicio, Date fechaFin, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "PeriodoAcademico{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", estado='" + estado + '\'' +
                '}';
    }
}