public class LoteDeCrachas {
    private final int contados;
    private final int esperados;

    public LoteDeCrachas(int contados, int esperados) {
        this.contados = contados;
        this.esperados = esperados;
    }

    // Solução: compare a contagem com a quantidade esperada. O resultado é verdadeiro.
    public boolean temDiferenca() {
        return contados != esperados;
    }

    public static void main(String[] args) {
        // Exercício: verifique se 6 crachás para 7 participantes indicam uma diferença.
        LoteDeCrachas lote = new LoteDeCrachas(6, 7);
        System.out.println("Há diferença: " + lote.temDiferenca());
    }
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
