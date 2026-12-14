public class DesafioDasFichas {
    public static void main(String[] args) {
        // Exercício: verifique se 8 fichas cabem na faixa de 3 a 7. Solução: confira os dois limites. O limite superior falha.
        int fichas = 8;
        int minimo = 3;
        int maximo = 7;
        boolean dentro = fichas >= minimo && fichas <= maximo;
        System.out.println("Dentro da faixa: " + dentro);
    }
}

// Aula 16 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 14/12/2026
