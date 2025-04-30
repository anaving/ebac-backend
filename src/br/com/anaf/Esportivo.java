package br.com.anaf;

public class Esportivo extends Carro {
    public Esportivo(String marca, String modelo, String cor, int ano) {
        super(marca, modelo, cor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Esportivo - " + marca + " " + modelo + ", " + cor + ", " + ano);
    }
}