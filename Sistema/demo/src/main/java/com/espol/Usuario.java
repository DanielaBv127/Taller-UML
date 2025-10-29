package com.espol;

public abstract class Usuario {
    protected String usuario;
    protected String contraseña;
    protected String nombre;
    protected String apellido;
    protected String rol;
    protected boolean logIn;
    protected boolean logOut;
    
    public boolean logIn(){
        logIn= true;
        logOut= false;
        System.out.println(nombre+ " inició sesión.");
        return logIn;
    }

    public void logOut(){
        logOut= true;
        logIn= false;
        System.out.println(nombre+" cerró sesión");
    }
}
