import java.util.function.IntUnaryOperator;

public class DesafioContagemRegressivaOperador {
    public static void main(String[] args) {
        // Desafio: aplique a operação duas vezes ao valor 5. A lambda transforma um número inteiro.
        IntUnaryOperator operacao = valor -> valor - 1;
        // andThen encadeia duas aplicações da mesma operação.
        System.out.println(operacao.andThen(operacao).applyAsInt(5));
    }
}

// Aula 13 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
