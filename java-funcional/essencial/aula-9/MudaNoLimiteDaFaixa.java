import java.util.function.IntPredicate;

public class MudaNoLimiteDaFaixa {
    public static void main(String[] args) {
        IntPredicate minima = altura -> altura >= 20;
        IntPredicate maxima = altura -> altura <= 30;
        // and exige que as duas condições sejam verdadeiras.
        IntPredicate faixa = minima.and(maxima);
        System.out.println(faixa.test(20));
        System.out.println(faixa.test(30));
    }
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
