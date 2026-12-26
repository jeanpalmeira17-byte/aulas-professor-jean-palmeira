// Desafio: some 9 e 4 pontos. A solução deve mostrar 13.
import java.util.function.IntBinaryOperator;

public class DesafioSomaDasPartidas {
    public static void main(String[] args) {
        // IntBinaryOperator recebe dois inteiros e produz um inteiro.
        IntBinaryOperator somar = (a, b) -> a + b;
        System.out.println(somar.applyAsInt(9, 4));
    }
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
