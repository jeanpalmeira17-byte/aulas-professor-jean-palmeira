public class RegistroComMediaFracionaria {
    private int soma;
    private int quantidade;

    void registrar(int leitura) {
        soma += leitura;
        quantidade++;
    }

    // Calcule a média depois de registrar pelo menos uma leitura.
    double media() {
        return (double) soma / quantidade;
    }

    public static void main(String[] args) {
        RegistroComMediaFracionaria registro = new RegistroComMediaFracionaria();
        registro.registrar(18);
        registro.registrar(21);
        registro.registrar(25);
        System.out.println(registro.media());
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
