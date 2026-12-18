// Desafio: conte as mudas de 12, 25 e 31 cm com altura de pelo menos 25 cm. A solução deve mostrar 2.
public class DesafioContadorDoViveiro {
    private int quantidade;

    // O objeto guarda apenas a quantidade de mudas selecionadas.
    void registrar(int altura) {
        if (altura >= 25) {
            quantidade++;
        }
    }

    public static void main(String[] args) {
        DesafioContadorDoViveiro contador = new DesafioContadorDoViveiro();
        for (int altura : new int[] {12, 25, 31}) {
            contador.registrar(altura);
        }
        System.out.println(contador.quantidade);
    }
}

// Aula 20 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
