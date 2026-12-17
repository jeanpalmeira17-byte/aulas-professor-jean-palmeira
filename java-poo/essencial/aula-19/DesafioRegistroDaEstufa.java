// Desafio: encontre a média de 17, 21 e 28 graus. A solução soma 66 e divide por 3 para obter 22.
public class DesafioRegistroDaEstufa {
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
        DesafioRegistroDaEstufa registro = new DesafioRegistroDaEstufa();
        registro.registrar(17);
        registro.registrar(21);
        registro.registrar(28);
        System.out.println(registro.media());
    }
}

// Aula 19 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
