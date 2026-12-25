public class DesafioFilaDeVisitasPainel {
    private final int etapas;

    DesafioFilaDeVisitasPainel(int etapas) {
        this.etapas = etapas;
    }

    // Desafio: Numere as visitas a partir de 1 em 5 etapas. Resultado esperado: 1, 2, 3, 4, 5.
    // O contador começa em 1 e avança uma unidade por vez.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        new DesafioFilaDeVisitasPainel(5).exibir();
    }
}

// Aula 24 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
