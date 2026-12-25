public class VariacaoFilaDeVisitasPainel {
    private final int etapas;

    VariacaoFilaDeVisitasPainel(int etapas) {
        this.etapas = etapas;
    }

    // Numere as visitas a partir de 1 em 4 etapas. Resultado esperado: 1, 2, 3, 4.
    // O contador começa em 1 e avança uma unidade por vez.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        new VariacaoFilaDeVisitasPainel(4).exibir();
    }
}

// Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
