import java.util.function.BiPredicate;

public class DesafioIdadeMinimaTeste {
    public static void main(String[] args) {
        // Desafio: com 11 anos e 2 vagas, a inscrição é possível? A solução exige idade mínima de 12 anos e vaga disponível.
        // BiPredicate testa dois argumentos e devolve um booleano.
        BiPredicate<Integer, Integer> aceita = (idade, vagas) -> idade >= 12 && vagas > 0;
        System.out.println(aceita.test(11, 2));
    }
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 31/12/2026
