import java.util.function.Function;

public class DesafioDoBilhete {
    public static void main(String[] args) {
        // Exercício: crie uma função que monte um bilhete. Solução: junte a frase ao nome recebido.
        Function<String, String> transformar = nome -> "Até logo, " + nome + "!";

        // apply fornece a entrada e devolve o resultado da expressão lambda.
        System.out.println(transformar.apply("Rui"));
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
