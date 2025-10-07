package ExerciciosVetores;

public class ExercicioInveterValor {
    public static void main(String[] args) {
        int[] vetor = {1, 2, 3, 4, 5};

        System.out.println("Vetor Original " + java.util.Arrays.toString(vetor));

        //invertendo o vetor
        for (int i = 0;  i < vetor.length / 2; i++) {
            int temp = vetor[1];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = temp;
        }

        System.out.println("Vetor invertido: " + java.util.Arrays.toString(vetor));
    }
}
