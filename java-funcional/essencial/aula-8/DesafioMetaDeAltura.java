// Desafio: use negate para testar 24 e 25 cm com meta de 25 cm.
import java.util.function.IntPredicate;

public class DesafioMetaDeAltura {
    public static void main(String[] args) {
        IntPredicate pronta = altura -> altura >= 25;
        // negate inverte o resultado do predicado.
        IntPredicate pequena = pronta.negate();
        System.out.println(pequena.test(24));
        System.out.println(pequena.test(25));
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
