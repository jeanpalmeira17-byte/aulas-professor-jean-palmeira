import java.util.function.IntBinaryOperator;

public class SobraDeFichasOperador {
    public static void main(String[] args) {
        // A lambda devolve o resto da divisão por um tamanho positivo.
        IntBinaryOperator sobra = (fichas, tamanho) -> fichas % tamanho;
        System.out.println(sobra.applyAsInt(38, 5));
    }
}

// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 29/12/2026
