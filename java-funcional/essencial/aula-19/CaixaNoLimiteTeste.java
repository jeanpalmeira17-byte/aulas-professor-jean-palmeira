import java.util.function.IntPredicate;

public class CaixaNoLimiteTeste {
    public static void main(String[] args) {
        // Variação: 10 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
        IntPredicate cabe = livros -> livros <= 10;
        System.out.println(cabe.test(10));
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
