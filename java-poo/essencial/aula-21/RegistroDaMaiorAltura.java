public class RegistroDaMaiorAltura {
    private int maior;

    // O construtor recebe a primeira altura para iniciar a comparação.
    RegistroDaMaiorAltura(int primeiraAltura) {
        maior = primeiraAltura;
    }

    void registrar(int altura) {
        if (altura > maior) {
            maior = altura;
        }
    }

    public static void main(String[] args) {
        RegistroDaMaiorAltura registro = new RegistroDaMaiorAltura(18);
        registro.registrar(25);
        registro.registrar(21);
        System.out.println(registro.maior);
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
