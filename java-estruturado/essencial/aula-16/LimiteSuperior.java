public class LimiteSuperior {
    public static void main(String[] args) {
        int fichas = 7;
        int minimo = 3;
        int maximo = 7;

        // O máximo faz parte da faixa: 7 atende a 3 ≤ fichas ≤ 7.
        boolean dentro = fichas >= minimo && fichas <= maximo;
        System.out.println("Dentro da faixa: " + dentro);
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
