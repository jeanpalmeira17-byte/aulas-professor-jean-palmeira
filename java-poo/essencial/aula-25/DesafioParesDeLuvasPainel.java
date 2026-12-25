public class DesafioParesDeLuvasPainel {
    private final int etapas;

    DesafioParesDeLuvasPainel(int etapas) {
        this.etapas = etapas;
    }

    // Desafio: Mostre o total de luvas a cada novo par em 5 etapas. Resultado esperado: 2, 4, 6, 8, 10.
    // Cada par contém duas luvas. Multiplique o índice por 2.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(i * 2);
        }
    }

    public static void main(String[] args) {
        new DesafioParesDeLuvasPainel(5).exibir();
    }
}

// Aula 25 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
