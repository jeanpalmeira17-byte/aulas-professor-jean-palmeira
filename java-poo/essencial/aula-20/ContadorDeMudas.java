public class ContadorDeMudas {
    private int quantidade;

    // O objeto guarda apenas a quantidade de mudas selecionadas.
    void registrar(int altura) {
        if (altura >= 20) {
            quantidade++;
        }
    }

    public static void main(String[] args) {
        ContadorDeMudas contador = new ContadorDeMudas();
        for (int altura : new int[] {15, 20, 25}) {
            contador.registrar(altura);
        }
        System.out.println(contador.quantidade);
    }
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
