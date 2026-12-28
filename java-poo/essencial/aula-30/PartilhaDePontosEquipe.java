public class PartilhaDePontosEquipe {
    private final int jogadores;

    PartilhaDePontosEquipe(int jogadores) {
        this.jogadores = jogadores;
    }

    // O objeto guarda o tamanho da equipe para dividir a pontuação.
    int repartir(int pontos) {
        return pontos / jogadores;
    }

    public static void main(String[] args) {
        PartilhaDePontosEquipe equipe = new PartilhaDePontosEquipe(4);
        System.out.println(equipe.repartir(24));
    }
}

// Aula 30 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/12/2026
