public class VariacaoContagemRegressivaPainel {
    private final int etapas;

    VariacaoContagemRegressivaPainel(int etapas) {
        this.etapas = etapas;
    }

    // Conte de trás para frente até 1 em 4 etapas. Resultado esperado: 4, 3, 2, 1.
    // Subtraia o índice do limite e acrescente 1 para incluir o último passo.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(etapas - i + 1);
        }
    }

    public static void main(String[] args) {
        new VariacaoContagemRegressivaPainel(4).exibir();
    }
}

// Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
