import java.util.function.IntUnaryOperator;

public class DobroDeCartoes {
    public static void main(String[] args) {
        // IntUnaryOperator recebe um inteiro e devolve outro inteiro.
        IntUnaryOperator dobro = quantidade -> quantidade * 2;
        System.out.println(dobro.applyAsInt(4));
    }
}
// Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
