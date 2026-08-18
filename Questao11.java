import java.util.Scanner;

public class Questao11 {
    static int maiorNumero(int[] nums) {
        int maior = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maior) {
                maior = nums[i];
            }
        }
        return maior;
    }

    static int menorNumero(int[] nums) {
        int menor = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < menor) {
                menor = nums[i];
            }
        }
        return menor;
    }

    static int quantidadePares(int[] nums) {
        int qtd = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                qtd++;
            }
        }
        return qtd;
    }

    static double calcularMedia(int[] nums) {
        int soma = 0;
        for (int i = 0; i < nums.length; i++) {
            soma += nums[i];
        }
        return (double) soma / nums.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[10];

        for (int i = 0; i < 10; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Maior número: " + maiorNumero(nums));
        System.out.println("Menor número: " + menorNumero(nums));
        System.out.println("Quantidade de pares: " + quantidadePares(nums));
        System.out.println("Média: " + calcularMedia(nums));
    }
}