public class ReservaDaSala {
    public static void main(String[] args) {
        boolean salaLivre = true;
        boolean horarioConfirmado = true;

        // && exige que a sala esteja livre e o horário esteja confirmado.
        boolean reservaPronta = salaLivre && horarioConfirmado;
        System.out.println("Reserva pronta: " + reservaPronta);
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
