public class MetaDeDesenhos {
    private final int quantidade;
    private final int meta;

    public MetaDeDesenhos(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Confira se 4 desenhos atingem a meta de 4. if executa o bloco apenas quando a comparação é verdadeira.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        }
    }

    public static void main(String[] args) {
        MetaDeDesenhos registro = new MetaDeDesenhos(4, 4);
        registro.exibir();
    }
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
