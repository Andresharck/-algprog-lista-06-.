import java.util.Scanner;

public class Exercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] mediaAluno = new double[10];
        int cont = 0;

        for (int i = 0; i < 10; i++) {
            double soma = 0;

            for (int j = 0; j < 4; j++) {
                System.out.println("Digite a nota " + (i + j) + "do aluno " + (i + 1) + ":");
                double nota = sc.nextDouble();
                soma += nota;

            }

            double media = soma / 4;
            mediaAluno[i] = media;

            if (media >= 7.0) {
                cont++;


            }

        }

        System.out.println("Quantidade de alunos com media maior que 7:  " + cont);

    }
}
