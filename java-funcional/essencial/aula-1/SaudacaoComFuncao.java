import java.util.function.Function;

public class SaudacaoComFuncao {
    public static void main(String[] args) {
        // Function<String, String> recebe um texto e devolve outro.
        // A seta -> separa a entrada (nome) da expressão que produz a saudação.
        Function<String, String> saudar = nome -> "Olá, " + nome + "!";

        // apply chama a função e entrega "Ana" como entrada.
        System.out.println(saudar.apply("Ana"));
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
