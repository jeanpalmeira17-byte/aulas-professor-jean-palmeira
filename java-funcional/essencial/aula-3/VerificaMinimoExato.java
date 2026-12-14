import java.util.function.Predicate;

public class VerificaMinimoExato {
    public static void main(String[] args) {
        // Use o mesmo Predicate em dois casos. Com >=, o mínimo exato é aceito.
        Predicate<Integer> atingiuMinimo = fichas -> fichas >= 3;
        System.out.println("3 fichas: " + atingiuMinimo.test(3));
        System.out.println("2 fichas: " + atingiuMinimo.test(2));
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
