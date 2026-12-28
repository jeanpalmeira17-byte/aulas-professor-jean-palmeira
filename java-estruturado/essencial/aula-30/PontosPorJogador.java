public class PontosPorJogador {
    // Divida 35 pontos entre 5 jogadores. Cada jogador recebe 7 pontos.
    static int repartir(int pontos, int jogadores) {
        return pontos / jogadores;
    }

    public static void main(String[] args) {
        System.out.println(repartir(35, 5));
    }
}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
