package br.com.ana.fabrica;

public class Rodar {
    public static void main(String[] args) {

        System.out.println("Marcas a frabricar:");
        FabricaDeCarro fabrica = new FabricaCarro();

        CarroPopular carroPopular = fabrica.criarCarroPopular();
        CarroSUV carroSUV = fabrica.criarCarroLuxo();

        carroPopular.exibirInfoPopular();
        carroSUV.exibirInfoSUV();
    }
}