public class DesafioContagemRegressivaPainel {
    private final int etapas;

    DesafioContagemRegressivaPainel(int etapas) {
        this.etapas = etapas;
    }

    // Desafio: Conte de trás para frente até 1 em 5 etapas. Resultado esperado: 5, 4, 3, 2, 1.
    // Subtraia o índice do limite e acrescente 1 para incluir o último passo.
    void exibir() {
        for (int i = 1; i <= etapas; i++) {
            System.out.println(etapas - i + 1);
        }
    }

    public static void main(String[] args) {
        new DesafioContagemRegressivaPainel(5).exibir();
    }
}

// Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
