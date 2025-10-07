import java.util.Scanner;

public class CalculadoraDeAposentadoria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Digite seu sexo (M/F): ");
        char sexo = sc.next().toUpperCase().charAt(0);

        System.out.print("Digite seus anos de contribuição: ");
        int contribuicao = sc.nextInt();

        int idadeMinima = (sexo == 'M') ? 65 : 62;
        int contribuicaoMinima = (sexo == 'M') ? 35 : 30;

        boolean podeAposentarPorIdade = idade >= idadeMinima;
        boolean podeAposentarPorTempo = contribuicao >= contribuicaoMinima;

        if (podeAposentarPorIdade || podeAposentarPorTempo) {
            System.out.println("Você já pode se aposentar!");
        } else {
            int anosFaltantesIdade = idadeMinima - idade;
            int anosFaltantesContrib = contribuicaoMinima - contribuicao;
            System.out.println("Faltam " + Math.min(anosFaltantesIdade, anosFaltantesContrib) + " anos para se aposentar.");
        }

        sc.close();
    }
}