import java.util.function.Function;

public class TituloEmMaiusculas {
    public static void main(String[] args) {
        // A função recebe o título e devolve uma versão em maiúsculas.
        Function<String, String> transformar = titulo -> titulo.toUpperCase(java.util.Locale.ROOT);

        // apply fornece a entrada e devolve o resultado da expressão lambda.
        System.out.println(transformar.apply("O jardim"));
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
