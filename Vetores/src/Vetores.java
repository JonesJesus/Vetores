public class Vetores {
    public static void main(String[] args) {
        //criando o vetor para armazenar 5 nomes
        String[] nomes  = new String[5];

        //enchendo o vetor
        nomes[0] = "Ana";
        nomes[1] = "Carlos";
        nomes[2] = "José";
        nomes[3] = "Jones";
        nomes[4] = "Jackson";

        //calculando o total de nomes
        System.out.println("Total de nomes: " + nomes.length);

        //buscando um elementoespecifico
        System.out.println("Terceiro nome: " + nomes[2]);

        //percorrendo e exebindo todos os nomes
        System.out.println("\nTodos os nomes: ");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println(( i+1) + ". " + nomes[i]);
        }

        //usando o for-each para exibir
        System.out.println("\nCom for-each: ");
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }

}
