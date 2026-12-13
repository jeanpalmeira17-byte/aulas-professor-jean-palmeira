import java.util.function.Function;

public class DesafioDoNomeCurto {
    public static void main(String[] args) {
        // Exercício: use a mesma lambda para contar as letras de dois nomes.
        // Solução: defina a função uma vez e chame apply com cada nome.
        Function<String, Integer> contar = nome -> nome.length();
        System.out.println(contar.apply("Ana"));
        System.out.println(contar.apply("Marina"));
    }
}

// Aula 2 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
