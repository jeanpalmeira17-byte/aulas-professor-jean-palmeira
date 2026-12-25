public class VariacaoPontosAcumulados {
    public static void main(String[] args) {
        // Some o número de cada rodada ao total anterior em 4 etapas. Resultado esperado: 1, 3, 6, 10.
        // O acumulador começa em zero e guarda a soma das rodadas.
        int total = 0;
        for (int i = 1; i <= 4; i++) {
            total += i;
            System.out.println(total);
        }
    }
}

// Aula 27 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 25/12/2026
