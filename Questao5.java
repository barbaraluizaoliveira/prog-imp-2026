import java.util.Scanner;

public class Questao5 {
    static double calcularVolume(double raio, double altura) {
        return Math.PI * raio * raio * altura;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double raio = sc.nextDouble();
        double altura = sc.nextDouble();

        System.out.printf("Volume da lata de óleo: %.2f m³%n", calcularVolume(raio, altura));
    }
}