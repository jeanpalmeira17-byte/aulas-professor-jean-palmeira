public class ConfirmacaoDaReserva {
    private final boolean salaLivre;
    private final boolean horarioConfirmado;

    public ConfirmacaoDaReserva(boolean salaLivre, boolean horarioConfirmado) {
        this.salaLivre = salaLivre;
        this.horarioConfirmado = horarioConfirmado;
    }

    // O método combina as duas condições guardadas neste objeto.
    public boolean estaPronta() {
        return salaLivre && horarioConfirmado;
    }

    public static void main(String[] args) {
        ConfirmacaoDaReserva reserva = new ConfirmacaoDaReserva(true, true);
        System.out.println("Reserva pronta: " + reserva.estaPronta());
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
