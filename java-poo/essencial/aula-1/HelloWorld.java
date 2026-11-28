public class HelloWorld {
    public static void main(String[] args) {
        // new cria um objeto da classe Saudacao.
        Saudacao saudacao = new Saudacao();

        // Chamamos o método do objeto para exibir a mensagem.
        saudacao.exibir();
    }
}

class Saudacao {
    // Este método define o comportamento do objeto.
    void exibir() {
        System.out.println("Olá, mundo!");
    }
}

// Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 28/11/2026
