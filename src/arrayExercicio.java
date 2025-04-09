import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class arrayExercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> masculino = new ArrayList<>();
        List<String> feminino = new ArrayList<>();

        System.out.println("Digite nome e sexo: Nome,Sexo ex: João,Mas.");
        System.out.println("aperta Enter sem digitar nada para fechar.");

        while (true) {
            System.out.print("Nome: ");
            String entrada = scanner.nextLine();

            if (entrada.trim().isEmpty()) {
                break;
        }

            String[] partes = entrada.split(",");
            if (partes.length != 2) {
                System.out.println("inválido. use o formato: Nome,Sexo");
                continue;
            }

            String nome = partes[0].trim();
            String sexo = partes[1].trim();

            if (sexo.equals("Mas")) {
                masculino.add(nome);
            } else if (sexo.equals("Fem")) {
                feminino.add(nome);
            } else {
                System.out.println("inválido. usar 'Mas' ou 'Fem'.");
            }
        }

        scanner.close();

        System.out.println("\nGrupo masculino:");
        for (String nome : masculino) {
            System.out.println("- " + nome);
        }

        System.out.println("\nGrupo Feminino:");
        for (String nome : feminino) {
            System.out.println("- " + nome);
        }
    }
}
