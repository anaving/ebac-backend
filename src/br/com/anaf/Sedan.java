package br.com.anaf;

public class Sedan extends Carro {
    public Sedan(String marca, String modelo, String cor, int ano) {
        super(marca, modelo, cor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Sedan - " + marca + " " + modelo + ", " + cor + ", " + ano);
    }
    }