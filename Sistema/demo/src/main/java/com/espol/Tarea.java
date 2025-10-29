package com.espol;

public class Tarea {
    private String titulo;
    private String descripcion;

    public Tarea(String titulo, String descripcion){
        this.titulo= titulo;
        this.descripcion= descripcion;
    }

    public void publicar(){
        System.out.println("Tarea publicada: "+titulo);
    }
}
