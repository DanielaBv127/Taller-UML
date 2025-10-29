package com.espol;

import java.util.ArrayList;
import java.util.List;

public class Foro {
    private String id;
    private List<String> comentarios= new ArrayList<>();

    public Foro(String id){
        this.id= id;
    }

    public void agregarComentario(Usuario usuario, String comentario){
        comentarios.add(comentario);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    
}
