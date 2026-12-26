// Desafio: some 9 e 4 pontos. A solução deve mostrar 13.
public class DesafioPlacarDoTorneio {
    private int pontos;

    // O método atualiza o placar do objeto a cada rodada.
    void registrar(int valor) {
        pontos += valor;
    }

    int total() {
        return pontos;
    }

    public static void main(String[] args) {
        DesafioPlacarDoTorneio placar = new DesafioPlacarDoTorneio();
        placar.registrar(9);
        placar.registrar(4);
        System.out.println(placar.total());
    }
}

// Aula 28 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 26/12/2026
