public class InventarioDeCadernos {
    private int total;

    void registrar(int quantidade) {
        // O objeto mantém o total entre as chamadas do método.
        total += quantidade;
    }

    public static void main(String[] args) {
        InventarioDeCadernos inventario = new InventarioDeCadernos();
        for (int quantidade : new int[] {2, 3, 4}) {
            inventario.registrar(quantidade);
        }
        System.out.println(inventario.total);
    }
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
