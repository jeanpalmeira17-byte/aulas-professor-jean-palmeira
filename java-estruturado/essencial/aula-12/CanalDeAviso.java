public class CanalDeAviso {
    public static void main(String[] args) {
        // O aviso pode ser enviado por e-mail ou SMS. Basta um canal disponível.
        boolean email = false;
        boolean sms = true;
        System.out.println("Pode enviar: " + (email || sms));
    }
}

// Aula 12 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 10/12/2026
