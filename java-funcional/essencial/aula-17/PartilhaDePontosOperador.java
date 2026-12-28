import java.util.function.IntBinaryOperator;

public class PartilhaDePontosOperador {
    public static void main(String[] args) {
        // A lambda divide os pontos pelo tamanho positivo da equipe.
        IntBinaryOperator repartir = (pontos, jogadores) -> pontos / jogadores;
        System.out.println(repartir.applyAsInt(24, 4));
    }
}

// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
