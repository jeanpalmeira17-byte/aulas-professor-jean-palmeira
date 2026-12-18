// Desafio: teste 24 e 25 cm com um limite inclusivo de 25 cm.
import java.util.function.IntPredicate;

public class DesafioMudaComAlturaMinima {
    public static void main(String[] args) {
        // IntPredicate recebe um inteiro e devolve um booleano.
        IntPredicate pronta = altura -> altura >= 25;
        System.out.println(pronta.test(24));
        System.out.println(pronta.test(25));
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
