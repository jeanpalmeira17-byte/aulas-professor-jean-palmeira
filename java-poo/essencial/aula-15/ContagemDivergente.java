public class ContagemDivergente {
    private final int contadas;
    private final int esperadas;

    public ContagemDivergente(int contadas, int esperadas) {
        this.contadas = contadas;
        this.esperadas = esperadas;
    }

    // O método compara as quantidades guardadas no objeto.
    public boolean temDiferenca() {
        return contadas != esperadas;
    }

    public static void main(String[] args) {
        ContagemDivergente caixa = new ContagemDivergente(4, 6);
        System.out.println("Quantidades diferentes: " + caixa.temDiferenca());
    }
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
