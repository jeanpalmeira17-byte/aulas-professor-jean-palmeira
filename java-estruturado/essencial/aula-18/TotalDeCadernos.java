public class TotalDeCadernos {
    public static void main(String[] args) {
        int[] caixas = {2, 3, 4};
        int total = 0;
        // Em cada volta, acrescente a quantidade da caixa atual.
        for (int quantidade : caixas) {
            total += quantidade;
        }
        System.out.println(total);
    }
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
