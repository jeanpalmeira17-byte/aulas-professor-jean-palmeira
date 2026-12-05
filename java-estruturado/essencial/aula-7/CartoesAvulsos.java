public class CartoesAvulsos {
    public static void main(String[] args) {
        // Exercício: agrupe 29 cartões em envelopes de 6 e descubra quantos sobram.
        int cartoes = 29;
        int porEnvelope = 6;
        // Solução: use % para calcular o resto da divisão, que é 5.
        System.out.println("Cartões avulsos: " + (cartoes % porEnvelope));
    }
}

// Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 05/12/2026
