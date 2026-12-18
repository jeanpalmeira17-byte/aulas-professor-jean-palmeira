import java.util.function.IntPredicate;

public class MudaAcimaDoLimite {
    public static void main(String[] args) {
        // IntPredicate recebe um inteiro e devolve um booleano.
        IntPredicate pronta = altura -> altura > 20;
        System.out.println(pronta.test(25));
        System.out.println(pronta.test(20));
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
