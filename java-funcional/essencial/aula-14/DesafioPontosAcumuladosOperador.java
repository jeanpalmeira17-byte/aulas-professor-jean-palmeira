import java.util.function.IntUnaryOperator;

public class DesafioPontosAcumuladosOperador {
    public static void main(String[] args) {
        // Desafio: aplique a operação duas vezes ao valor 5. A lambda transforma um número inteiro.
        IntUnaryOperator operacao = valor -> valor + 3;
        // andThen encadeia duas aplicações da mesma operação.
        System.out.println(operacao.andThen(operacao).applyAsInt(5));
    }
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
