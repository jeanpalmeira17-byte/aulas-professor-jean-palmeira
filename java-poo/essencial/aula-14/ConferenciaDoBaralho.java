public class ConferenciaDoBaralho {
    private final int contadas;
    private final int esperadas;

    public ConferenciaDoBaralho(int contadas, int esperadas) {
        this.contadas = contadas;
        this.esperadas = esperadas;
    }

    // Solução: o método compara as quantidades do objeto.
    public boolean estaCompleto() {
        return contadas == esperadas;
    }

    public static void main(String[] args) {
        // Exercício: descubra se as 12 cartas contadas correspondem às 12 esperadas.
        ConferenciaDoBaralho baralho = new ConferenciaDoBaralho(12, 12);
        System.out.println("Baralho completo: " + baralho.estaCompleto());
    }
}

// Aula 14 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
