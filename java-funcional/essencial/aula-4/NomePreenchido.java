import java.util.function.Predicate;

public class NomePreenchido {
    public static void main(String[] args) {
        // A lambda retorna true se o texto tiver algo além de espaços.
        Predicate<String> preenchido = nome -> !nome.trim().isEmpty();
        System.out.println(preenchido.test("Ana"));
        System.out.println(preenchido.test(" "));
    }
}
// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
