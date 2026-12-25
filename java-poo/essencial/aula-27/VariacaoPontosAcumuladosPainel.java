public class VariacaoPontosAcumuladosPainel {
    private final int etapas;

    VariacaoPontosAcumuladosPainel(int etapas) {
        this.etapas = etapas;
    }

    // Some o número de cada rodada ao total anterior em 4 etapas. Resultado esperado: 1, 3, 6, 10.
    // O acumulador começa em zero e guarda a soma das rodadas.
    void exibir() {
        int total = 0;
        for (int i = 1; i <= etapas; i++) {
            total += i;
            System.out.println(total);
        }
    }

    public static void main(String[] args) {
        new VariacaoPontosAcumuladosPainel(4).exibir();
    }
}

// Aula 27 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
