package br.com.ana.fabrica;

class Gol implements CarroPopular {
    @Override
    public void exibirInfoPopular() {
        System.out.println("Gol - Carro Popular");
    }
}

class BMW implements CarroSUV {
    @Override
    public void exibirInfoSUV() {
        System.out.println("BMW x3 - Carro SUV");
    }
}
