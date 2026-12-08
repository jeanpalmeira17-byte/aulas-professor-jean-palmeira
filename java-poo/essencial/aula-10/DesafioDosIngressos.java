public class DesafioDosIngressos {
    private final int quantidade;
    private final int meta;

    public DesafioDosIngressos(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Exercício: confira se 9 ingressos atingem a meta de 9. Solução: if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        } else {
            System.out.println("Meta pendente");
        }
    }

    public static void main(String[] args) {
        DesafioDosIngressos registro = new DesafioDosIngressos(9, 9);
        registro.exibir();
    }
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
