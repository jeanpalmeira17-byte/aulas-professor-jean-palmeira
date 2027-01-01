import java.util.function.BiPredicate;

public class DesafioSemCredencialTeste {
    public static void main(String[] args) {
        // Desafio: com convite 0 e ingresso 0, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: não.
        // BiPredicate testa dois argumentos e devolve um booleano.
        BiPredicate<Integer, Integer> aceita = (convite, ingresso) -> convite == 1 || ingresso == 1;
        System.out.println(aceita.test(0, 0));
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
