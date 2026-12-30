public class EspacoNaCaixaInventario {
    private final int limite;

    EspacoNaCaixaInventario(int limite) {
        this.limite = limite;
    }

    // Exemplo: 8 livros cabem em uma caixa para 10? Sim. O operador <= inclui a igualdade.
    boolean cabe(int livros) {
        return livros <= limite;
    }

    public static void main(String[] args) {
        EspacoNaCaixaInventario caixa = new EspacoNaCaixaInventario(10);
        System.out.println(caixa.cabe(8));
    }
}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
