package br.com.anaf;

public class Demo {
    public static void main(String[] args) {
        ListaDeCarros<Carro> lista = new ListaDeCarros<>();

        lista.adicionarCarro(new Sedan("Toyota", "Corolla", "Prata", 2020));
        lista.adicionarCarro(new SUV("Jeep", "Renegade", "Preta", 2021));
        lista.adicionarCarro(new Esportivo("Ferrari", "488 Spider", "Vermelha", 2023));

        lista.exibirTodos();
    }
}