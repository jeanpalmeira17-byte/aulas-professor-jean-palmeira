public class BalancoDaOficina {
    private final int quantidade;
    private final int meta;

    public BalancoDaOficina(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Confira se 4 peças atingem a meta de 6. if executa um bloco quando a condição é verdadeira e else executa o outro quando é falsa.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        } else {
            System.out.println("Meta pendente");
        }
    }

    public static void main(String[] args) {
        BalancoDaOficina registro = new BalancoDaOficina(4, 6);
        registro.exibir();
    }
}

// Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
