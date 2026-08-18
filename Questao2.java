import java.util.Scanner;

public class Questao2 {
    static double maiorAltura(double[] alturas) {
        double maior = alturas[0];
        for (int i = 1; i < alturas.length; i++) {
            if (alturas[i] > maior) {
                maior = alturas[i];
            }
        }
        return maior;
    }

    static double menorAltura(double[] alturas) {
        double menor = alturas[0];
        for (int i = 1; i < alturas.length; i++) {
            if (alturas[i] < menor) {
                menor = alturas[i];
            }
        }
        return menor;
    }

    static double mediaHomens(int[] sexos, double[] alturas) {
        double soma = 0;
        int qtd = 0;
        for (int i = 0; i < sexos.length; i++) {
            if (sexos[i] == 2) {
                soma += alturas[i];
                qtd++;
            }
        }
        return soma / qtd;
    }

    static int quantidadeMulheres(int[] sexos) {
        int qtd = 0;
        for (int i = 0; i < sexos.length; i++) {
            if (sexos[i] == 1) {
                qtd++;
            }
        }
        return qtd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] sexos = new int[10];
        double[] alturas = new double[10];

        for (int i = 0; i < 10; i++) {
            sexos[i] = sc.nextInt();
            alturas[i] = sc.nextDouble();
        }

        System.out.printf("Maior altura: %.2f m%n", maiorAltura(alturas));
        System.out.printf("Menor altura: %.2f m%n", menorAltura(alturas));
        System.out.printf("Média de altura dos homens: %.2f m%n", mediaHomens(sexos, alturas));
        System.out.println("Número de mulheres: " + quantidadeMulheres(sexos));
    }
}