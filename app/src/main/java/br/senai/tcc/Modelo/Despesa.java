package br.senai.tcc.Modelo;

public class Despesa {
    private int id;
    private String descricao;
    private double valor;
    private String Data;


    public Despesa(int id, String descricao, double valor, String data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        Data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData() {
        return Data;
    }

    public void setData(String data) {
        Data = data;
    }
}
