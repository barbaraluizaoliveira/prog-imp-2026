import java.util.ArrayList;
import java.util.Scanner;

public class Questao10 {
    static double calcularTotal(ArrayList<Double> precos) {
        double total = 0;
        for (int i = 0; i < precos.size(); i++) {
            total += precos.get(i);
        }
        return total;
    }

    static double calcularDesconto(double total) {
        if (total > 500) {
            return total * 0.15;
        } else if (total > 200) {
            return total * 0.10;
        } else {
            return 0;
        }
    }

    static double calcularValorFinal(double total, double desconto) {
        return total - desconto;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> precos = new ArrayList<Double>();

        double preco = sc.nextDouble();
        while (preco != 0) {
            precos.add(preco);
            preco = sc.nextDouble();
        }

        double total = calcularTotal(precos);
        double desconto = calcularDesconto(total);
        double valorFinal = calcularValorFinal(total, desconto);

        System.out.printf("Total da compra: %.2f%n", total);
        System.out.printf("Desconto: %.2f%n", desconto);
        System.out.printf("Valor final: %.2f%n", valorFinal);
    }
}