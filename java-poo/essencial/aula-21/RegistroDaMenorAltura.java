public class RegistroDaMenorAltura {
    private int menor;

    // O construtor recebe a primeira altura para iniciar a comparação.
    RegistroDaMenorAltura(int primeiraAltura) {
        menor = primeiraAltura;
    }

    void registrar(int altura) {
        if (altura < menor) {
            menor = altura;
        }
    }

    public static void main(String[] args) {
        RegistroDaMenorAltura registro = new RegistroDaMenorAltura(18);
        registro.registrar(25);
        registro.registrar(21);
        System.out.println(registro.menor);
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
