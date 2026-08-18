import java.util.ArrayList;
import java.util.Scanner;

public class Questao12 {
    static int calcularQuantidade(ArrayList<Integer> nums) {
        return nums.size();
    }

    static int calcularSoma(ArrayList<Integer> nums) {
        int soma = 0;
        for (int i = 0; i < nums.size(); i++) {
            soma += nums.get(i);
        }
        return soma;
    }

    static double calcularMedia(ArrayList<Integer> nums) {
        return (double) calcularSoma(nums) / calcularQuantidade(nums);
    }

    static int calcularMaior(ArrayList<Integer> nums) {
        int maior = nums.get(0);
        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i) > maior) {
                maior = nums.get(i);
            }
        }
        return maior;
    }

    static int calcularMenor(ArrayList<Integer> nums) {
        int menor = nums.get(0);
        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i) < menor) {
                menor = nums.get(i);
            }
        }
        return menor;
    }

    static int calcularPares(ArrayList<Integer> nums) {
        int qtd = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                qtd++;
            }
        }
        return qtd;
    }

    static int calcularImpares(ArrayList<Integer> nums) {
        int qtd = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 != 0) {
                qtd++;
            }
        }
        return qtd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<Integer>();

        int valor = sc.nextInt();
        while (valor != -1) {
            nums.add(valor);
            valor = sc.nextInt();
        }

        System.out.println("Quantidade de números: " + calcularQuantidade(nums));
        System.out.println("Soma: " + calcularSoma(nums));
        System.out.println("Média: " + calcularMedia(nums));
        System.out.println("Maior número: " + calcularMaior(nums));
        System.out.println("Menor número: " + calcularMenor(nums));
        System.out.println("Quantidade de pares: " + calcularPares(nums));
        System.out.println("Quantidade de ímpares: " + calcularImpares(nums));
    }
}