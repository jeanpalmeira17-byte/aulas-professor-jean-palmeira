import java.util.function.IntPredicate;

public class DesafioCaixaLotadaTeste {
    public static void main(String[] args) {
        // Desafio: 12 livros cabem em uma caixa para 10? Não. O operador <= inclui a igualdade.
        IntPredicate cabe = livros -> livros <= 10;
        System.out.println(cabe.test(12));
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
