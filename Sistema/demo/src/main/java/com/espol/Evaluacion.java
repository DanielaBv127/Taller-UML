package com.espol;

public class Evaluacion {
    private String titulo;
    private double puntajeMaximo;
    private double notaObtenida;

    public Evaluacion(String titulo, double puntajeMaximo){
        this.titulo= titulo;
        this.puntajeMaximo= puntajeMaximo;
    }

    public void asignarNota(double nota){
        this.notaObtenida= nota;
    }

    public double getNotaObtenida(){
        return notaObtenida;
    }
}
