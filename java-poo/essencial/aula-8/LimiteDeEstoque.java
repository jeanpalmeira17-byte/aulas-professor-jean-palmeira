public class LimiteDeEstoque {
    private final int estoque;
    private final int minimo;

    public LimiteDeEstoque(int estoque, int minimo) {
        this.estoque = estoque;
        this.minimo = minimo;
    }

    // O método devolve true quando o estoque atinge ou supera o mínimo.
    public boolean atingiuMinimo() {
        return estoque >= minimo;
    }

    public static void main(String[] args) {
        LimiteDeEstoque prateleira = new LimiteDeEstoque(8, 6);
        System.out.println("Estoque suficiente: " + prateleira.atingiuMinimo());
    }
}

// Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 06/12/2026
