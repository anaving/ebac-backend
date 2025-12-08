package br.com.aninha;

import org.junit.Test;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.assertTrue;

public class PrimeiroTests {

    @Test
    public  void deveConterApenasFem() {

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



        List<Pessoas> fem = pessoa.stream()
                .filter(p -> {
                    if (p.getSexo().equals("fem")) {
                        return true;
                    } else {
                        return false;
                    }
                })
                .collect(Collectors.toList());

        assertTrue(
                fem.stream().allMatch(p -> p.getSexo().equals("fem"))
                );
    }
}
