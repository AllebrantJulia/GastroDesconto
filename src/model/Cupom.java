package model;

public class Cupom {
    private int id;
    private String titulo;
    private String descricao;
    private double percentual;
    private String validade;
    private Restaurante restaurante;

    public Cupom(int id, String titulo, String descricao, double percentual, String validade, Restaurante restaurante) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.percentual = percentual;
        this.validade = validade;
        this.restaurante = restaurante;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPercentual() {
        return percentual;
    }

    public String getValidade() {
        return validade;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPercentual(double percentual) {
        this.percentual = percentual;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }   
}
