package ExerciciosVetores;

public class ExercicioContagemElementos {
    public static void main(String[] args) {
        int[] vetor = {2, 4, 5, 8, 2, 10, 2, 4};
        int numeroContar = 2;
        int contador = 0;

        for (int elemento : vetor) {
            if (elemento == numeroContar) {
                contador ++;
            }
        }
        System.out.println("O número " + numeroContar + " aparece " + contador + " vezes");
    }
}
