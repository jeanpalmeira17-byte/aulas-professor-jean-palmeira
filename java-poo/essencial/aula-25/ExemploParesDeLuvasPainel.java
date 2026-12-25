public class ExemploParesDeLuvasPainel {
    private final int etapas;

    ExemploParesDeLuvasPainel(int etapas) {
        this.etapas = etapas;
    }

    // Mostre o total de luvas a cada novo par em 3 etapas. Resultado esperado: 2, 4, 6.
    // Cada par contém duas luvas. Multiplique o índice por 2.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(i * 2);
        }
    }

    public static void main(String[] args) {
        new ExemploParesDeLuvasPainel(3).exibir();
    }
}

// Aula 25 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
