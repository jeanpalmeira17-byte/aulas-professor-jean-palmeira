import java.util.function.Predicate;

public class MinimoDeFichas {
    public static void main(String[] args) {
        // Predicate recebe um valor e responde com verdadeiro ou falso.
        Predicate<Integer> atingiuMinimo = fichas -> fichas >= 3;
        // test aplica a condição ao número fornecido.
        System.out.println(atingiuMinimo.test(5));
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
