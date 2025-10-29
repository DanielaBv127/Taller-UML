package com.espol;

public class PersonalAcademico extends Usuario{
    public void reportarError(String email, String contenido){
        System.out.println("Error reportado por "+ email+": "+contenido);
    }

    public void solicitarAsesoramientoDelSistema(String email, String contenido){
        System.out.println("Asesoramiento solicitado por "+email+": "+contenido);
    }

    public void comentarEnForo(Foro foro, String comentario){
        foro.agregarComentario(this, comentario);
    }
}
