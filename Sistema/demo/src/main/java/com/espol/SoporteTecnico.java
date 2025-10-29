package com.espol;

public class SoporteTecnico extends Usuario {
    public void brindarAsistencia(Usuario usuario){
        System.out.println("Soporte técnico brinda asistencia a "+ usuario.nombre);
    }

    public void resolverProblemaTecnico(Usuario usuario){
        System.out.println("Soporte técnico resuelve problema técnico reportado por "+ usuario.nombre);
    }

    public void derivarProblemaGestion(Administrador admin){
        System.out.println("Problemas de gestión derivado al administrador "+ admin.nombre);
    }

}