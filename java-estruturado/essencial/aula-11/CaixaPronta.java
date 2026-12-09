public class CaixaPronta {
    public static void main(String[] args) {
        // Exercício: uma caixa só pode sair quando está lacrada e etiquetada.
        boolean lacrada = false;
        boolean etiquetada = true;
        // Solução: combine os requisitos com o operador lógico E. Se um for falso, a saída fica pendente.
        System.out.println("Caixa pronta: " + (lacrada && etiquetada));
    }
}

// Aula 11 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 09/12/2026
