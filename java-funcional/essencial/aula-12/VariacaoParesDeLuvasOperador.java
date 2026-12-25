import java.util.function.IntUnaryOperator;

public class VariacaoParesDeLuvasOperador {
    public static void main(String[] args) {
        // A lambda transforma um número inteiro.
        IntUnaryOperator operacao = valor -> valor * 2;
        // andThen encadeia duas aplicações da mesma operação.
        System.out.println(operacao.andThen(operacao).applyAsInt(4));
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
