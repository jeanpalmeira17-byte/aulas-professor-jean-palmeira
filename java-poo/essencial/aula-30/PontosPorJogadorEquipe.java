public class PontosPorJogadorEquipe {
    private final int jogadores;

    PontosPorJogadorEquipe(int jogadores) {
        this.jogadores = jogadores;
    }

    // O objeto guarda o tamanho da equipe para dividir a pontuação.
    int repartir(int pontos) {
        return pontos / jogadores;
    }

    public static void main(String[] args) {
        PontosPorJogadorEquipe equipe = new PontosPorJogadorEquipe(5);
        System.out.println(equipe.repartir(35));
    }
}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
