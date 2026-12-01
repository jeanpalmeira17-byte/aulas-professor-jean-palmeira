public class LivrosNaEstante {
    private final int quantidade;

    public LivrosNaEstante(int quantidade) {
        // Cada objeto guarda a quantidade inteira que recebeu.
        this.quantidade = quantidade;
    }

    public void exibir() {
        System.out.println("Livros na estante: " + quantidade);
    }

    public static void main(String[] args) {
        LivrosNaEstante estante = new LivrosNaEstante(3);
        estante.exibir();
    }
}

// Aula 3 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/12/2026
