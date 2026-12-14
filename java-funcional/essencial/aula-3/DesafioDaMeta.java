import java.util.function.Predicate;

public class DesafioDaMeta {
    public static void main(String[] args) {
        // Exercício: teste 7 e 8 contra uma meta de 8 fichas.
        // Solução: use a mesma condição nos dois testes com test.
        Predicate<Integer> alcancouMeta = fichas -> fichas >= 8;
        System.out.println("7 fichas: " + alcancouMeta.test(7));
        System.out.println("8 fichas: " + alcancouMeta.test(8));
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
