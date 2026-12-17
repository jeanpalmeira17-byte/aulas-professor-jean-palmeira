// Desafio: some um a 6 e depois dobre o resultado para obter 14.
import java.util.function.IntUnaryOperator;

public class DesafioAjusteDeLeitura {
    public static void main(String[] args) {
        // andThen soma uma unidade primeiro e depois dobra o resultado.
        IntUnaryOperator dobrar = valor -> valor * 2;
        IntUnaryOperator somarUm = valor -> valor + 1;
        System.out.println(somarUm.andThen(dobrar).applyAsInt(6));
    }
}

// Aula 6 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 17/12/2026
