// Desafio: some 4, 1 e 6 cadernos. A solução soma as três quantidades e mostra 11.
public class DesafioInventarioDaBiblioteca {
    private int total;

    void registrar(int quantidade) {
        // O objeto mantém o total entre as chamadas do método.
        total += quantidade;
    }

    public static void main(String[] args) {
        DesafioInventarioDaBiblioteca inventario = new DesafioInventarioDaBiblioteca();
        for (int quantidade : new int[] {4, 1, 6}) {
            inventario.registrar(quantidade);
        }
        System.out.println(inventario.total);
    }
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
