package model;

public class Avaliacao {
    private int id;
    private Usuario usuario;
    private Restaurante restaurante;
    private int nota;
    private String comentario;

    public Avaliacao(int id, Usuario usuario, Restaurante restaurante, int nota, String comentario) {
        this.id = id;
        this.usuario = usuario;
        this.restaurante = restaurante;
        this.nota = nota;
        this.comentario = comentario;
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}


