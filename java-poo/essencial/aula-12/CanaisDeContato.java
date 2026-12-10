public class CanaisDeContato {
    private final boolean email;
    private final boolean sms;

    public CanaisDeContato(boolean email, boolean sms) {
        this.email = email;
        this.sms = sms;
    }

    // O aviso pode ser enviado por e-mail ou SMS. Basta um canal disponível.
    public boolean podeEnviar() {
        return email || sms;
    }

    public static void main(String[] args) {
        CanaisDeContato canais = new CanaisDeContato(false, true);
        System.out.println("Pode enviar: " + canais.podeEnviar());
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
