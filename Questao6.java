import java.util.Scanner;

public class Questao6 {
    static double calcularPotencia(double massa, double altura, double tempo) {
        double g = 9.81;
        double potenciaWatts = (massa * g * altura) / tempo;
        return potenciaWatts / 745.6999;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double massa = sc.nextDouble();
        double altura = sc.nextDouble();
        double tempo = sc.nextDouble();

        System.out.printf("Potência necessária: %.3f hp%n", calcularPotencia(massa, altura, tempo));
    }
}