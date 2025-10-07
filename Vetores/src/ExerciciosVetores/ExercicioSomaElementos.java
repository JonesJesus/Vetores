package ExerciciosVetores;

public class ExercicioSomaElementos {
    public static void main(String[] args) {
        int[] numeros = {5, 10, 15, 20, 25};
        int soma = 0;

        //solucao 1: loop for tradicional
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i]; // soma = soma + numeros[i]
        }
        System.out.println("Soma dos elementos: " + soma);

        //solucao 2: loop for-each(mais simples)
         soma = 0; //reiniciando a soma
        for (int numero : numeros) {
            soma += numero;
        }

        System.out.println("Soma  com for-each: " + soma);
    }
}
