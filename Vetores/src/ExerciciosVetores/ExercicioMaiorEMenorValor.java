package ExerciciosVetores;

public class ExercicioMaiorEMenorValor {
    public static void main(String[] args) {
        double[] valores = {3.5, 7.2, 1.8, 9.4, 2.1};

        //inicializa com o primeiro elemento do vetor
        double maior = valores [0];
        double menor = valores [0];

        //percoco a partir do segundo  elemento
        for (int i = 1; i < valores.length; i++) {
            if (valores[i] > maior) {
                maior = valores [i];
            }
            if (valores[i] < menor) {
                menor = valores[i];
            }
        }
        System.out.println("Vetor: " + java.util.Arrays.toString(valores));
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
    }
}
