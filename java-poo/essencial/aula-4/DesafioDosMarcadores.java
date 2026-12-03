public class DesafioDosMarcadores {
    private final int primeiro;
    private final int segundo;

    public DesafioDosMarcadores(int primeiro, int segundo) {
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    // Desafio: descubra quantos marcadores sobram ao distribuir 5 de um total de 12. Solução: O sinal - calcula a diferença. A ordem dos valores importa.
    public int calcular() {
        return primeiro - segundo;
    }

    public static void main(String[] args) {
        DesafioDosMarcadores registro = new DesafioDosMarcadores(12, 5);
        System.out.println("Marcadores restantes: " + registro.calcular());
    }
}

// Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 03/12/2026
