import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Pessoa> pessoas = new HashSet<>();

        // Adicionando pessoas (com repetidos)
        pessoas.add(new Pessoa("João", 25));
        pessoas.add(new Pessoa("Maria", 30));
        pessoas.add(new Pessoa("João", 25)); // repetido
        pessoas.add(new Pessoa("Ana", 22));
        pessoas.add(new Pessoa("Maria", 30)); // repetido

        // Resultado final
        System.out.println("Quantidade de pessoas no conjunto: " + pessoas.size());

        System.out.println("\nPessoas no conjunto:");
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }

        // Explicação
        System.out.println("\nExplicação:");
        System.out.println("O HashSet não permite elementos duplicados.");
        System.out.println("Como os métodos equals() e hashCode() foram sobrescritos,");
        System.out.println("duas pessoas com o mesmo nome e idade são consideradas iguais.");
        System.out.println("Por isso, os objetos repetidos não foram adicionados ao conjunto.");
    }
}