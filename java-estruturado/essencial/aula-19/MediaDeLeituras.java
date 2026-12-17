public class MediaDeLeituras {
    public static void main(String[] args) {
        int[] leituras = {18, 21, 24};
        int soma = 0;
        for (int leitura : leituras) {
            soma += leitura;
        }
        // A conversão permite manter uma parte decimal.
        System.out.println((double) soma / leituras.length);
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
