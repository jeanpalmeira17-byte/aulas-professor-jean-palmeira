public class SeloDeLeitura {
    private final int quantidade;
    private final int meta;

    public SeloDeLeitura(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Confira se 12 páginas atingem a meta de 10. if executa o bloco apenas quando a comparação é verdadeira.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        }
    }

    public static void main(String[] args) {
        SeloDeLeitura registro = new SeloDeLeitura(12, 10);
        registro.exibir();
    }
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
