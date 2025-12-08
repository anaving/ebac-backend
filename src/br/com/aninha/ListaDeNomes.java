package br.com.aninha;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListaDeNomes {

    public static void main(String[] args) {

        List<Pessoas> pessoa = Stream.of(
                new Pessoas("Julia", "fem"),
                new Pessoas("Marina", "fem"),
                new Pessoas("Paula", "fem"),
                new Pessoas("Fernanda", "fem"),

                new Pessoas("Carlos", "mas"),
                new Pessoas("Marcos", "mas"),
                new Pessoas("João", "mas"),
                new Pessoas("Pedro", "mas"),
                new Pessoas("Ricardo", "mas")
        ).collect(Collectors.toList());



        pessoa.stream()
                .filter(p -> {
                    if (p.getSexo().equals("fem")) {
                        return true;
                    } else {
                        return false;
                    }
                })
                .forEach( p -> System.out.println(p.getNome()));
    }
}
