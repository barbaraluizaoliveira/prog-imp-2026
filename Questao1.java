import java.util.Scanner;

public class Questao1 {
    static double paraFahrenheit(double c) {
        return c * 1.8 + 32;
    }

    static double paraKelvin(double c) {
        return c + 273.15;
    }

    static double paraReaumur(double c) {
        return c * 0.8;
    }

    static double paraRankine(double c) {
        return c * 1.8 + 491.67;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius = sc.nextDouble();

        System.out.println("Fahrenheit: " + paraFahrenheit(celsius));
        System.out.println("Kelvin: " + paraKelvin(celsius));
        System.out.println("Réaumur: " + paraReaumur(celsius));
        System.out.println("Rankine: " + paraRankine(celsius));
    }
}