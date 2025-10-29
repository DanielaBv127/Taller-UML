package com;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Incidente {
    private int id;
    private Date fecha_reportado;
    private String estado;
    private String titulo;
    private String descripcion;
    private List<String> log_actualizaciones= new ArrayList<>();
    private Date fecha_cerrado;
    private String tipo;

    public Incidente(int id, String titulo, String tipo, String descripcion){
        this.id= id;
        this.titulo= titulo;
        this.tipo= tipo;
        this.descripcion= descripcion;
        this.fecha_reportado= new Date();
        this.estado= "Abierto";
    }

    public void agregarActualizacion(String mensaje){
        log_actualizaciones.add(mensaje);
    }

    public void cerrarIncidente(){
        this.estado= "Cerrado";
        this.fecha_cerrado= new Date();
    }
}
