// Desafio: confira se 19 e 30 cm pertencem à faixa inclusiva de 20 a 30 cm.
import java.util.function.IntPredicate;

public class DesafioFaixaDeMudas {
    public static void main(String[] args) {
        IntPredicate minima = altura -> altura >= 20;
        IntPredicate maxima = altura -> altura <= 30;
        // and exige que as duas condições sejam verdadeiras.
        IntPredicate faixa = minima.and(maxima);
        System.out.println(faixa.test(19));
        System.out.println(faixa.test(30));
    }
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
