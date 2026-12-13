import java.util.function.Function;

public class ContagemDeLetras {
    public static void main(String[] args) {
        // A lambda recebe uma palavra e devolve sua contagem como Integer.
        Function<String, Integer> contarLetras = palavra -> palavra.length();
        System.out.println(contarLetras.apply("vaso"));
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
