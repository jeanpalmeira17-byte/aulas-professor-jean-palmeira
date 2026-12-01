public class RecebimentoDeLivros {
    private final int naEstante;
    private final int recebidos;

    public RecebimentoDeLivros(int naEstante, int recebidos) {
        this.naEstante = naEstante;
        this.recebidos = recebidos;
    }

    // Solução: o método soma as quantidades guardadas pelo objeto.
    public int calcularTotal() {
        return naEstante + recebidos;
    }

    public static void main(String[] args) {
        // Exercício: use o objeto para calcular o total de 5 livros e 2 recebidos.
        RecebimentoDeLivros estante = new RecebimentoDeLivros(5, 2);
        System.out.println("Livros na estante: " + estante.calcularTotal());
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
