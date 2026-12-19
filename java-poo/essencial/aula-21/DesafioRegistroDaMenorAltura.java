// Desafio: encontre a menor altura entre 19, 13 e 22 cm. A solução deve mostrar 13.
public class DesafioRegistroDaMenorAltura {
    private int menor;

    // O construtor recebe a primeira altura para iniciar a comparação.
    DesafioRegistroDaMenorAltura(int primeiraAltura) {
        menor = primeiraAltura;
    }

    void registrar(int altura) {
        if (altura < menor) {
            menor = altura;
        }
    }

    public static void main(String[] args) {
        DesafioRegistroDaMenorAltura registro = new DesafioRegistroDaMenorAltura(19);
        registro.registrar(13);
        registro.registrar(22);
        System.out.println(registro.menor);
    }
}

// Aula 21 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
