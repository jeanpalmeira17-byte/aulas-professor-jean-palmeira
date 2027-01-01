import java.util.function.BiPredicate;

public class EntradaComIngressoTeste {
    public static void main(String[] args) {
        // Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
        // BiPredicate testa dois argumentos e devolve um booleano.
        BiPredicate<Integer, Integer> aceita = (convite, ingresso) -> convite == 1 || ingresso == 1;
        System.out.println(aceita.test(0, 1));
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
