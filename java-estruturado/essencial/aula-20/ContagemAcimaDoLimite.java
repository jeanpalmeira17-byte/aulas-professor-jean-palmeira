public class ContagemAcimaDoLimite {
    public static void main(String[] args) {
        int[] alturas = {15, 20, 25};
        int quantidade = 0;
        // Some uma unidade somente quando a muda ultrapassar o limite.
        for (int altura : alturas) {
            if (altura > 20) {
                quantidade++;
            }
        }
        System.out.println(quantidade);
    }
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
