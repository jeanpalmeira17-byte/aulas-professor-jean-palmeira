public class EtiquetaAusente {
    public static void main(String[] args) {
        int[] codigos = {101, 103, 109};
        boolean encontrado = false;
        // A variável mantém a informação sobre a ocorrência.
        for (int codigo : codigos) {
            if (codigo == 105) {
                encontrado = true;
            }
        }
        System.out.println(encontrado);
    }
}

// Aula 22 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
