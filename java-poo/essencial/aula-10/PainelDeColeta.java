public class PainelDeColeta {
    private final int quantidade;
    private final int meta;

    public PainelDeColeta(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Confira se 8 garrafas atingem a meta de 6. if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        } else {
            System.out.println("Meta pendente");
        }
    }

    public static void main(String[] args) {
        PainelDeColeta registro = new PainelDeColeta(8, 6);
        registro.exibir();
    }
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
