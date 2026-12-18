// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
public class DesafioMudasDoViveiro {
    public static void main(String[] args) {
        int[] alturas = {12, 25, 31};
        int quantidade = 0;
        // Some uma unidade somente quando a muda atingir o limite.
        for (int altura : alturas) {
            if (altura >= 25) {
                quantidade++;
            }
        }
        System.out.println(quantidade);
    }
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
