public class FaixaDeFichas {
    public static void main(String[] args) {
        int fichas = 5;
        int minimo = 3;
        int maximo = 7;
        // Para ficar na faixa de 3 a 7, o valor precisa atender aos dois limites, incluindo as pontas.
        boolean naFaixa = fichas >= minimo && fichas <= maximo;
        System.out.println("Dentro da faixa: " + naFaixa);
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
