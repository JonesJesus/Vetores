package ExerciciosVetores;

public class ExercicioBuscaSimples {
    public static void main(String[] args) {
        int[] vetor  = {10, 20, 30, 40, 50};
        int numeroProcurado = 30;
        boolean encontrado = false;
        int posicao = -1;

        //solucao 1: busca sequencial
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == numeroProcurado) {
                encontrado = true;
                posicao = i;
                break; //parar a busca quabdo encotnrar
            }
        }
        if (encontrado) {
            System.out.println("Número " + numeroProcurado + " encontrado na posição  " + posicao);
        } else {
            System.out.println("Número " + numeroProcurado + " não encotnrado no vetor");
        }
    }
}
