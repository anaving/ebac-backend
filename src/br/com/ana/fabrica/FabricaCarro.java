package br.com.ana.fabrica;

public class FabricaCarro implements FabricaDeCarro {
    @Override
    public CarroPopular criarCarroPopular() {
        return new Gol();
    }

    @Override
    public CarroSUV criarCarroLuxo() {
        return new BMW();
    }
}