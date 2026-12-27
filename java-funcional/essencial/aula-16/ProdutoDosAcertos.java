import java.util.function.IntBinaryOperator;

public class ProdutoDosAcertos {
    public static void main(String[] args) {
        // A lambda multiplica os dois valores enviados a applyAsInt.
        IntBinaryOperator pontuar = (acertos, valor) -> acertos * valor;
        System.out.println(pontuar.applyAsInt(4, 3));
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 27/12/2026
