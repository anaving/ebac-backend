import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class Pessoa {
    private String nome;
    private String genero;

    public Pessoa(String nome, String genero) {
        this.nome = nome;
        this.genero = genero;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    @Override
    public String toString() {
        return nome + " (" + genero + ")";
}
}

public class ListaNomes {
    public static void main(String[] args) {
        listName();
    }

    private static void listName() {
        System.out.println("****** ListName ******");

        List<Pessoa> lista = new ArrayList<>();
        lista.add(new Pessoa("Amanda", "Feminino"));
        lista.add(new Pessoa("Antonio", "Masculino"));
        lista.add(new Pessoa("Rafael", "Masculino"));
        lista.add(new Pessoa("Bianca", "Feminino"));
        lista.add(new Pessoa("Carla", "Feminino"));

        Collections.sort(lista, Comparator
                .comparing(Pessoa::getGenero)
                .thenComparing(Pessoa::getNome));




    for (Pessoa pessoa : lista) {
            System.out.println(pessoa);
        }
    }
}
