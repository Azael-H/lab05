package com.tecsup.demo.model.entities;

import java.io.Serializable;

public class Asistencia implements Serializable {
    private int codigo;
    private int codigoSesion;
    private int codigoDetalle;
    private String estado;

    // Campos adicionales para joins
    private int codigoMatricula;
    private String nombresAlumno;
    private String apellidosAlumno;

    public Asistencia() {}

    public Asistencia(int codigo, int codigoSesion, int codigoDetalle, String estado) {
        this.codigo = codigo;
        this.codigoSesion = codigoSesion;
        this.codigoDetalle = codigoDetalle;
        this.estado = estado;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public int getCodigoSesion() { return codigoSesion; }
    public void setCodigoSesion(int codigoSesion) { this.codigoSesion = codigoSesion; }

    public int getCodigoDetalle() { return codigoDetalle; }
    public void setCodigoDetalle(int codigoDetalle) { this.codigoDetalle = codigoDetalle; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public int getCodigoMatricula() { return codigoMatricula; }
    public void setCodigoMatricula(int codigoMatricula) { this.codigoMatricula = codigoMatricula; }

    public String getNombresAlumno() { return nombresAlumno; }
    public void setNombresAlumno(String nombresAlumno) { this.nombresAlumno = nombresAlumno; }

    public String getApellidosAlumno() { return apellidosAlumno; }
    public void setApellidosAlumno(String apellidosAlumno) { this.apellidosAlumno = apellidosAlumno; }

    @Override
    public String toString() {
        return "Asistencia{" +
                "codigo=" + codigo +
                ", codigoSesion=" + codigoSesion +
                ", codigoDetalle=" + codigoDetalle +
                ", estado='" + estado + '\'' +
                '}';
    }
}