package br.com.anaf;

public abstract class Carro {
    protected String marca;
    protected String modelo;
    protected String cor;
    protected int ano;

    public Carro(String marca, String modelo, String cor, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    public abstract void exibirInfo();
}