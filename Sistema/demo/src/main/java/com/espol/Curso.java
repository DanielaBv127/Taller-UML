package com.espol;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String id;
    private String titulo;
    private Profesor profesor_responsable;
    private List<Estudiante> estudiantesInscritos= new ArrayList<>();
    private List<Estudiante> estudiantesEnEsperaDeInscripcion= new ArrayList<>();
    private List<ActividadSumativa> actividadesSumativas= new ArrayList<>();
    private List<Foro> foros= new ArrayList<>();

    public Curso(String id, String titulo){
        this.id= id;
        this.titulo= titulo;
    }

    public void agregarEstudianteEnEspera(Estudiante e){
        estudiantesEnEsperaDeInscripcion.add(e);
    }

    public void confirmarInscripcion(String usuarioEstudiante){
        System.out.println("Inscripción confirmada para: "+usuarioEstudiante);
    }

    public void agregarActividadSumativa(ActividadSumativa act){
        actividadesSumativas.add(act);
    }

    public void agregarForo(Foro f){
        foros.add(f);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Profesor getProfesor_responsable() {
        return profesor_responsable;
    }

    public void setProfesor_responsable(Profesor profesor_responsable) {
        this.profesor_responsable = profesor_responsable;
    }

    


}
