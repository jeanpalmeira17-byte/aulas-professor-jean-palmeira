public class CaixaNoLimiteInventario {
    private final int limite;

    CaixaNoLimiteInventario(int limite) {
        this.limite = limite;
    }

    // Variação: 10 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
    boolean cabe(int livros) {
        return livros <= limite;
    }

    public static void main(String[] args) {
        CaixaNoLimiteInventario caixa = new CaixaNoLimiteInventario(10);
        System.out.println(caixa.cabe(10));
    }
}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
