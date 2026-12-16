public class InventarioComCaixaVazia {
    private int total;

    void registrar(int quantidade) {
        // A caixa vazia contribui com zero. O objeto mantém o total entre as chamadas do método.
        total += quantidade;
    }

    public static void main(String[] args) {
        InventarioComCaixaVazia inventario = new InventarioComCaixaVazia();
        for (int quantidade : new int[] {2, 0, 5}) {
            inventario.registrar(quantidade);
        }
        System.out.println(inventario.total);
    }
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
