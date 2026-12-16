import java.util.function.IntUnaryOperator;

public class TriploDeCartoes {
    public static void main(String[] args) {
        // IntUnaryOperator recebe um inteiro e devolve outro inteiro.
        IntUnaryOperator triplo = quantidade -> quantidade * 3;
        System.out.println(triplo.applyAsInt(4));
    }
}
// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
