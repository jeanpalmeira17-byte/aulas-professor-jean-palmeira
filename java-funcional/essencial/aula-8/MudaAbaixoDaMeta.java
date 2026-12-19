import java.util.function.IntPredicate;

public class MudaAbaixoDaMeta {
    public static void main(String[] args) {
        IntPredicate pronta = altura -> altura >= 25;
        // negate inverte o resultado do predicado.
        IntPredicate pequena = pronta.negate();
        System.out.println(pequena.test(25));
        System.out.println(pequena.test(26));
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
