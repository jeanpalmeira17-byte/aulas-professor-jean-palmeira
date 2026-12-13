import java.util.function.Function;

public class TamanhoDeDuasPalavras {
    public static void main(String[] args) {
        // Defina a transformação uma vez e use apply para cada entrada.
        Function<String, Integer> contar = palavra -> palavra.length();
        System.out.println(contar.apply("livro"));
        System.out.println(contar.apply("estante"));
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
