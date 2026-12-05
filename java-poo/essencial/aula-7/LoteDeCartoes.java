public class LoteDeCartoes {
    private final int cartoes;
    private final int porEnvelope;

    public LoteDeCartoes(int cartoes, int porEnvelope) {
        this.cartoes = cartoes;
        this.porEnvelope = porEnvelope;
    }

    // Solução: use % para calcular o resto da divisão, que é 5.
    public int contarAvulsos() {
        return cartoes % porEnvelope;
    }

    public static void main(String[] args) {
        // Exercício: agrupe 29 cartões em envelopes de 6 e descubra quantos sobram.
        LoteDeCartoes lote = new LoteDeCartoes(29, 6);
        System.out.println("Cartões avulsos: " + lote.contarAvulsos());
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
