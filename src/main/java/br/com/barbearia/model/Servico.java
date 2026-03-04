package br.com.barbearia.model;

public enum Servico {

    CABELO(40.0, 30),
    BARBA(35.0, 30),
    BARBOTERAPIA(45.0, 30),
    CABELO_BARBA(70.0, 60),
    CABELO_BARBOTERAPIA(80.0, 60);

    private double preco;
    private int duracaoMinutos;

    Servico(double preco, int duracaoMinutos) {
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public double getPreco() {
        return preco;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }
}