public class CatalogadorDeLote {
    // O objeto usa o início e o limite recebidos para listar as etiquetas.
    void listar(int inicio, int total) {
        for (int caixa = inicio; caixa <= total; caixa++) {
            System.out.println("Caixa " + caixa);
        }
    }

    public static void main(String[] args) {
        new CatalogadorDeLote().listar(2, 4);
    }
}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
