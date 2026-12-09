public class InspecaoDaCaixa {
    private final boolean lacrada;
    private final boolean etiquetada;

    public InspecaoDaCaixa(boolean lacrada, boolean etiquetada) {
        this.lacrada = lacrada;
        this.etiquetada = etiquetada;
    }

    // Solução: combine os requisitos com o operador lógico E. Se um for falso, a saída fica pendente.
    public boolean estaPronta() {
        return lacrada && etiquetada;
    }

    public static void main(String[] args) {
        // Exercício: uma caixa só pode sair quando está lacrada e etiquetada.
        InspecaoDaCaixa caixa = new InspecaoDaCaixa(false, true);
        System.out.println("Caixa pronta: " + caixa.estaPronta());
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
