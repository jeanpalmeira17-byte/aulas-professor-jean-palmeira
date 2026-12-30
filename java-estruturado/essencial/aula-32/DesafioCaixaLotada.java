public class DesafioCaixaLotada {
    // Desafio: 12 livros cabem em uma caixa para 10? Não. O operador <= inclui a igualdade.
    static boolean cabe(int livros, int limite) {
        return livros <= limite;
    }

    public static void main(String[] args) {
        System.out.println(cabe(12, 10));
    }
}

// Aula 32 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 30/12/2026
