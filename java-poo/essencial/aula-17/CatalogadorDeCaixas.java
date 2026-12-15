public class CatalogadorDeCaixas {
    // O objeto usa o limite recebido para listar as etiquetas.
    void listar(int total) {
        for (int caixa = 1; caixa <= total; caixa++) {
            System.out.println("Caixa " + caixa);
        }
    }

    public static void main(String[] args) {
        new CatalogadorDeCaixas().listar(3);
    }
}
// Aula 17 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
