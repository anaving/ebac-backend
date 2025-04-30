package br.com.anaf;

public class SUV extends Carro {
    public SUV(String marca, String modelo, String cor, int ano) {
        super(marca, modelo, cor, ano);
    }

    @Override
    public void exibirInfo() {
        System.out.println("SUV - " + marca + " " + modelo + ", " + cor + ", " + ano);
    }
}