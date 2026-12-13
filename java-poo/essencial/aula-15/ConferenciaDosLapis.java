public class ConferenciaDosLapis {
    private final int contados;
    private final int esperados;

    public ConferenciaDosLapis(int contados, int esperados) {
        this.contados = contados;
        this.esperados = esperados;
    }

    // O método retorna falso se as quantidades forem iguais.
    public boolean temDiferenca() {
        return contados != esperados;
    }

    public static void main(String[] args) {
        ConferenciaDosLapis caixa = new ConferenciaDosLapis(8, 8);
        System.out.println("Há diferença: " + caixa.temDiferenca());
    }
}

// Aula 15 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 13/12/2026
