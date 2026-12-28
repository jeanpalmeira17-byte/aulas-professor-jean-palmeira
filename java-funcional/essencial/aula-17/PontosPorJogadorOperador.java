import java.util.function.IntBinaryOperator;

public class PontosPorJogadorOperador {
    public static void main(String[] args) {
        // A lambda divide os pontos pelo tamanho positivo da equipe.
        IntBinaryOperator repartir = (pontos, jogadores) -> pontos / jogadores;
        System.out.println(repartir.applyAsInt(35, 5));
    }
}

// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
