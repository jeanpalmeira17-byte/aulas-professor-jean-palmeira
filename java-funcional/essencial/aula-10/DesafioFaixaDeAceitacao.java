// Desafio: use or para identificar 19 cm e 31 cm fora da faixa inclusiva.
import java.util.function.IntPredicate;

public class DesafioFaixaDeAceitacao {
    public static void main(String[] args) {
        IntPredicate pequena = altura -> altura < 20;
        IntPredicate alta = altura -> altura > 30;
        // or aceita quando pelo menos uma condição é verdadeira.
        IntPredicate fora = pequena.or(alta);
        System.out.println(fora.test(19));
        System.out.println(fora.test(31));
    }
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
