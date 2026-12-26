import java.util.function.IntBinaryOperator;

public class SomaDasRodadas {
    public static void main(String[] args) {
        // IntBinaryOperator recebe dois inteiros e produz um inteiro.
        IntBinaryOperator somar = (a, b) -> a + b;
        System.out.println(somar.applyAsInt(7, 5));
    }
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
