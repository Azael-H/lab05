package com.tecsup.demo.model.entities;

import java.io.Serializable;

public class Evaluacion implements Serializable {
    private int codigo;
    private String codigoCurso;
    private String nombre;
    private double peso;

    public Evaluacion() {}

    public Evaluacion(int codigo, String codigoCurso, String nombre, double peso) {
        this.codigo = codigo;
        this.codigoCurso = codigoCurso;
        this.nombre = nombre;
        this.peso = peso;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    @Override
    public String toString() {
        return "Evaluacion{" +
                "codigo=" + codigo +
                ", codigoCurso='" + codigoCurso + '\'' +
                ", nombre='" + nombre + '\'' +
                ", peso=" + peso +
                '}';
    }
}