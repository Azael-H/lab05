package com.tecsup.demo.model.entities;

import java.io.Serializable;
import java.util.Date;

public class SesionClase implements Serializable {
    private int codigo;
    private String codigoCurso;
    private int codigoPeriodo;
    private Date fecha;
    private String tema;

    public SesionClase() {}

    public SesionClase(int codigo, String codigoCurso, int codigoPeriodo, Date fecha, String tema) {
        this.codigo = codigo;
        this.codigoCurso = codigoCurso;
        this.codigoPeriodo = codigoPeriodo;
        this.fecha = fecha;
        this.tema = tema;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }

    public int getCodigoPeriodo() { return codigoPeriodo; }
    public void setCodigoPeriodo(int codigoPeriodo) { this.codigoPeriodo = codigoPeriodo; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }

    @Override
    public String toString() {
        return "SesionClase{" +
                "codigo=" + codigo +
                ", codigoCurso='" + codigoCurso + '\'' +
                ", codigoPeriodo=" + codigoPeriodo +
                ", fecha=" + fecha +
                ", tema='" + tema + '\'' +
                '}';
    }
}