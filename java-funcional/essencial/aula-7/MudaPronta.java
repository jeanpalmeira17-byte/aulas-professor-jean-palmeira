import java.util.function.IntPredicate;

public class MudaPronta {
    public static void main(String[] args) {
        // IntPredicate recebe um inteiro e devolve um booleano.
        IntPredicate pronta = altura -> altura >= 20;
        System.out.println(pronta.test(15));
        System.out.println(pronta.test(20));
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
