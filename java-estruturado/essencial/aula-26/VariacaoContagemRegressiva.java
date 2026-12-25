public class VariacaoContagemRegressiva {
    public static void main(String[] args) {
        // Conte de trás para frente até 1 em 4 etapas. Resultado esperado: 4, 3, 2, 1.
        // Subtraia o índice do limite e acrescente 1 para incluir o último passo.
        for (int i = 1; i <= 4; i++) {
            System.out.println(4 - i + 1);
        }
    }
}

// Aula 26 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
