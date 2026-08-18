import java.util.Scanner;

public class Questao8 {
    static int calcularHoras(int segundos) {
        return segundos / 3600;
    }

    static int calcularMinutos(int segundos) {
        return (segundos % 3600) / 60;
    }

    static int calcularSegundosRestantes(int segundos) {
        return segundos % 60;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int segundos = sc.nextInt();

        System.out.println(calcularHoras(segundos) + " hora(s)");
        System.out.println(calcularMinutos(segundos) + " minuto(s)");
        System.out.println(calcularSegundosRestantes(segundos) + " segundo(s)");
    }
}