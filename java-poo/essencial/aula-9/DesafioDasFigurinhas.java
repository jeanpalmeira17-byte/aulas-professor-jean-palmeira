public class DesafioDasFigurinhas {
    private final int quantidade;
    private final int meta;

    public DesafioDasFigurinhas(int quantidade, int meta) {
        this.quantidade = quantidade;
        this.meta = meta;
    }

    // Exercício: confira se 3 figurinhas atingem a meta de 5. Solução: if executa o bloco apenas quando a comparação é verdadeira.
    public void exibir() {
        if (quantidade >= meta) {
            System.out.println("Meta atingida");
        }
    }

    public static void main(String[] args) {
        DesafioDasFigurinhas registro = new DesafioDasFigurinhas(3, 5);
        registro.exibir();
    }
}

// Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 08/12/2026
