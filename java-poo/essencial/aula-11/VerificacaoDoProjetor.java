public class VerificacaoDoProjetor {
    private final boolean disponivel;
    private final boolean caboConectado;

    public VerificacaoDoProjetor(boolean disponivel, boolean caboConectado) {
        this.disponivel = disponivel;
        this.caboConectado = caboConectado;
    }

    // Um único requisito falso é suficiente para impedir a confirmação.
    public boolean estaPronto() {
        return disponivel && caboConectado;
    }

    public static void main(String[] args) {
        VerificacaoDoProjetor projetor = new VerificacaoDoProjetor(true, false);
        System.out.println("Equipamento pronto: " + projetor.estaPronto());
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
