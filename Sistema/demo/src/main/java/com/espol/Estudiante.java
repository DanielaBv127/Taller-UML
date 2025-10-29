package com.espol;

public class Estudiante extends PersonalAcademico {
    public void solicitarInscripcionCurso(Curso curso){
        curso.agregarEstudianteEnEspera(this);
        System.out.println(nombre+" solicita inscripción en el curso: "+curso.getTitulo());
    }

    public void realizarActividadSumativa(Curso curso, ActividadSumativa actividadSumativa){
        System.out.println(nombre+" realiza la actividad "+actividadSumativa.getTitulo()+" del curso "+ curso.getTitulo());
    }
    
}
