public class DesafioLoteFinal {
    // Desafio: peça ao objeto as etiquetas de 4 a 6. A solução passa esses dois limites ao método.
    void listar(int inicio, int total) {
        for (int caixa = inicio; caixa <= total; caixa++) {
            System.out.println("Caixa " + caixa);
        }
    }

    public static void main(String[] args) {
        new DesafioLoteFinal().listar(4, 6);
    }
}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
