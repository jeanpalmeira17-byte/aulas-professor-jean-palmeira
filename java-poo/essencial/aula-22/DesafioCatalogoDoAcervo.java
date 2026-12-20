// Desafio: procure o código 109 no catálogo. A solução deve indicar que ele existe.
public class DesafioCatalogoDoAcervo {
    private final int[] codigos = {101, 103, 109};

    // O método devolve um booleano indicando se o código faz parte do catálogo.
    boolean contem(int procurado) {
        boolean encontrado = false;
        for (int codigo : codigos) {
            if (codigo == procurado) {
                encontrado = true;
            }
        }
        return encontrado;
    }

    public static void main(String[] args) {
        DesafioCatalogoDoAcervo catalogo = new DesafioCatalogoDoAcervo();
        System.out.println(catalogo.contem(109));
    }
}

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
