public class OpcoesDoPedido {
    private final boolean retirada;
    private final boolean entrega;

    public OpcoesDoPedido(boolean retirada, boolean entrega) {
        this.retirada = retirada;
        this.entrega = entrega;
    }

    // O OU lógico também é verdadeiro quando as duas opções estão disponíveis.
    public boolean temOpcao() {
        return retirada || entrega;
    }

    public static void main(String[] args) {
        OpcoesDoPedido pedido = new OpcoesDoPedido(true, true);
        System.out.println("Há uma opção disponível: " + pedido.temOpcao());
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
