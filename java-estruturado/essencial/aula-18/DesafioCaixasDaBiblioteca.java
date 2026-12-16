// Desafio: some 4, 1 e 6 cadernos. A solução soma as três quantidades e mostra 11.
public class DesafioCaixasDaBiblioteca {
    public static void main(String[] args) {
        int[] caixas = {4, 1, 6};
        int total = 0;
        // Em cada volta, acrescente a quantidade da caixa atual.
        for (int quantidade : caixas) {
            total += quantidade;
        }
        System.out.println(total);
    }
}
// Aula 18 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
