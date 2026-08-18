import java.util.Scanner;

public class Questao3 {
    static double calcularMedia(double[] salarios) {
        double soma = 0;
        for (int i = 0; i < salarios.length; i++) {
            soma += salarios[i];
        }
        return soma / salarios.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] salarios = new double[n];

        for (int i = 0; i < n; i++) {
            salarios[i] = sc.nextDouble();
        }

        System.out.printf("Média salarial: %.2f%n", calcularMedia(salarios));
    }
}