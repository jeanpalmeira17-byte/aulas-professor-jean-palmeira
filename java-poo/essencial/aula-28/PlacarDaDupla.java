public class PlacarDaDupla {
    private int pontos;

    // O método atualiza o placar do objeto a cada rodada.
    void registrar(int valor) {
        pontos += valor;
    }

    int total() {
        return pontos;
    }

    public static void main(String[] args) {
        PlacarDaDupla placar = new PlacarDaDupla();
        placar.registrar(8);
        placar.registrar(6);
        System.out.println(placar.total());
    }
}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
