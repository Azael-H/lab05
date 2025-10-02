package com.tecsup.demo.model.entities;

import java.io.Serializable;
import java.util.Date;

public class Matricula implements Serializable {
    private int codigo;
    private String codigoAlumno;
    private int codigoPeriodo;
    private Date fecha;
    private String estado;

    // Campos adicionales para joins
    private String nombresAlumno;
    private String apellidosAlumno;
    private String nombrePeriodo;

    public Matricula() {}

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getCodigoAlumno() { return codigoAlumno; }
    public void setCodigoAlumno(String codigoAlumno) { this.codigoAlumno = codigoAlumno; }

    public int getCodigoPeriodo() { return codigoPeriodo; }
    public void setCodigoPeriodo(int codigoPeriodo) { this.codigoPeriodo = codigoPeriodo; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getNombresAlumno() { return nombresAlumno; }
    public void setNombresAlumno(String nombresAlumno) { this.nombresAlumno = nombresAlumno; }

    public String getApellidosAlumno() { return apellidosAlumno; }
    public void setApellidosAlumno(String apellidosAlumno) { this.apellidosAlumno = apellidosAlumno; }

    public String getNombrePeriodo() { return nombrePeriodo; }
    public void setNombrePeriodo(String nombrePeriodo) { this.nombrePeriodo = nombrePeriodo; }
}