// Desafio: procure o código 110 na lista 103, 103 e 109. A solução mantém a posição -1, pois o código está ausente.
public class DesafioBuscaSemResultado {
    public static void main(String[] args) {
        int[] codigos = {103, 103, 109};
        int posicao = -1;
        // O índice começa em zero e break interrompe a busca.
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == 110) {
                posicao = i;
                break;
            }
        }
        System.out.println(posicao);
    }
}

// Aula 23 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
