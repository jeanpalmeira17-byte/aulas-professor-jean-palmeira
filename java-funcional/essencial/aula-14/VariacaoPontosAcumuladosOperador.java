import java.util.function.IntUnaryOperator;

public class VariacaoPontosAcumuladosOperador {
    public static void main(String[] args) {
        // A lambda transforma um número inteiro.
        IntUnaryOperator operacao = valor -> valor + 3;
        // andThen encadeia duas aplicações da mesma operação.
        System.out.println(operacao.andThen(operacao).applyAsInt(4));
    }
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
