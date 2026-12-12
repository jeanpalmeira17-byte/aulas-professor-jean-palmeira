import java.util.function.Function;

public class DobroDeFichas {
    public static void main(String[] args) {
        // A função recebe uma quantidade de fichas e devolve o dobro.
        Function<Integer, Integer> transformar = fichas -> fichas * 2;

        // apply fornece a entrada e devolve o resultado da expressão lambda.
        System.out.println(transformar.apply(4));
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
