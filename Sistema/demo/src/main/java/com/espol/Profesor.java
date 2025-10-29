package com.espol;

public class Profesor extends PersonalAcademico{
    public void cargarActividadSumativa(Curso curso, ActividadSumativa actividadSumativa){
        curso.agregarActividadSumativa(actividadSumativa);
    }

    public void calificarActividadSumativa(Curso curso, Estudiante estudiante, ActividadSumativa actividadSumativa){
        System.out.println(nombre+ " calificó la actividad "+actividadSumativa.getTitulo());
    }

    public void aceptarInscripcion(Curso curso, String usuarioEst){
        curso.confirmarInscripcion(usuarioEst);
    }

    public Foro crearNuevoForo(String id){
        Foro foro= new Foro(id);
        curso.agregarForo(foro);
        return foro;
    }
}
