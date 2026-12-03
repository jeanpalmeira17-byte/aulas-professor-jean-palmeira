public class DevolucaoParcial {
    private final int primeiro;
    private final int segundo;

    public DevolucaoParcial(int primeiro, int segundo) {
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    // Variação: calcule quantas caixas ainda precisam ser devolvidas. Solução: O sinal - calcula a diferença. A ordem dos valores importa.
    public int calcular() {
        return primeiro - segundo;
    }

    public static void main(String[] args) {
        DevolucaoParcial registro = new DevolucaoParcial(10, 4);
        System.out.println("Caixas para devolver: " + registro.calcular());
    }
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
