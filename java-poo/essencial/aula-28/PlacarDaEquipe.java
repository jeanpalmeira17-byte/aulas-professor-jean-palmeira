public class PlacarDaEquipe {
    private int pontos;

    // O método atualiza o placar do objeto a cada rodada.
    void registrar(int valor) {
        pontos += valor;
    }

    int total() {
        return pontos;
    }

    public static void main(String[] args) {
        PlacarDaEquipe placar = new PlacarDaEquipe();
        placar.registrar(7);
        placar.registrar(5);
        System.out.println(placar.total());
    }
}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
