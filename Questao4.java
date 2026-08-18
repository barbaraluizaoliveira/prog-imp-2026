import java.util.Scanner;

public class Questao4 {
    static int calcularAzulejos(double alturaParede, double larguraParede, double alturaAzulejo, double larguraAzulejo) {
        double areaParede = alturaParede * larguraParede;
        double areaAzulejo = alturaAzulejo * larguraAzulejo;
        return (int) Math.ceil(areaParede / areaAzulejo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double alturaParede = sc.nextDouble();
        double larguraParede = sc.nextDouble();
        double alturaAzulejo = sc.nextDouble();
        double larguraAzulejo = sc.nextDouble();

        System.out.println("Quantidade de azulejos necessários: " + calcularAzulejos(alturaParede, larguraParede, alturaAzulejo, larguraAzulejo));
    }
}