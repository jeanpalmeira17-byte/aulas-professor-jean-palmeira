public class FaixaComExtremos {
    private final int minimo;
    private final int maximo;

    public FaixaComExtremos(int minimo, int maximo) {
        this.minimo = minimo;
        this.maximo = maximo;
    }

    // A faixa inclui a primeira e a última quantidade.
    public boolean contem(int quantidade) {
        return quantidade >= minimo && quantidade <= maximo;
    }

    public static void main(String[] args) {
        FaixaComExtremos faixa = new FaixaComExtremos(3, 7);
        System.out.println("Dentro da faixa: " + faixa.contem(7));
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
