import java.util.function.Predicate;

public class DesafioCodigoVazio {
    public static void main(String[] args) {
        // Desafio: teste um código com três espaços. A solução usa trim para remover os espaços e obter false.
        Predicate<String> preenchido = codigo -> !codigo.trim().isEmpty();
        System.out.println(preenchido.test(" A12 "));
        System.out.println(preenchido.test("   "));
    }
}
// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
