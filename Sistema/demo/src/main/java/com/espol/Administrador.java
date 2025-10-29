package com.espol;

public class Administrador extends Usuario {
    public void crearUsuario(String usuario, String contraseña, String rol){
        System.out.println("Administrador crea usuario: "+usuario+ " con rol "+ rol);
    }

    public void asignarPermisos(String usuario, String permiso){
        System.out.println("Permiso "+permiso+" asignado al usuario "+ usuario);
    }

    public void actualizarSoftware(){
        System.out.println("Actualizando sistema...");
    }

    public void asignarResponsable(Curso curso, Profesor profesor_responsable){
        curso.setProfesor_responsable(profesor_responsable);
        System.out.println("Profesor responsable: "+ profesor_responsable.nombre+ " asignado al curso "+curso.getTitulo());
    }
}
