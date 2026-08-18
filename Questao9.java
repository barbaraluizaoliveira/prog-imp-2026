import java.util.Scanner;

public class Questao9 {
    static double calcularMediaAluno(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    static String determinarSituacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    static double calcularMediaGeral(double[] medias) {
        double soma = 0;
        for (int i = 0; i < medias.length; i++) {
            soma += medias[i];
        }
        return soma / medias.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] medias = new double[n];

        for (int i = 0; i < n; i++) {
            double n1 = sc.nextDouble();
            double n2 = sc.nextDouble();
            double n3 = sc.nextDouble();
            double media = calcularMediaAluno(n1, n2, n3);
            medias[i] = media;
            System.out.println("Aluno " + (i + 1) + " - Média: " + media + " - " + determinarSituacao(media));
        }

        System.out.println("Média geral da turma: " + calcularMediaGeral(medias));
    }
}