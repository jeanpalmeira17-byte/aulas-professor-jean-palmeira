import java.util.function.IntUnaryOperator;

public class VariacaoContagemRegressivaOperador {
    public static void main(String[] args) {
        // A lambda transforma um número inteiro.
        IntUnaryOperator operacao = valor -> valor - 1;
        // andThen encadeia duas aplicações da mesma operação.
        System.out.println(operacao.andThen(operacao).applyAsInt(4));
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
