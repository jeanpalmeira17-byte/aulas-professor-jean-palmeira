public class DesafioCaixaLotadaInventario {
    private final int limite;

    DesafioCaixaLotadaInventario(int limite) {
        this.limite = limite;
    }

    // Desafio: 12 livros cabem em uma caixa para 10? Não. O operador <= inclui a igualdade.
    boolean cabe(int livros) {
        return livros <= limite;
    }

    public static void main(String[] args) {
        DesafioCaixaLotadaInventario caixa = new DesafioCaixaLotadaInventario(10);
        System.out.println(caixa.cabe(12));
    }
}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
