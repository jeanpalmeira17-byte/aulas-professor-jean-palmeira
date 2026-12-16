// Desafio: escreva uma lambda que quadruplique uma quantidade.
import java.util.function.IntUnaryOperator;

public class DesafioQuatroVezesCartoes {
    public static void main(String[] args) {
        // IntUnaryOperator recebe um inteiro e devolve outro inteiro.
        IntUnaryOperator quadruplo = quantidade -> quantidade * 4;
        System.out.println(quadruplo.applyAsInt(4));
    }
}
// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
