import java.util.Scanner;

public class exercicio_1_ler_numeros_inteiros_ate_digitar_zero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números inteiros (digite 0 para encerrar):");
        int num = sc.nextInt(), soma = 0;
        while (num != 0) {
            soma = soma + num;
            System.out.println("Você digitou: " + num);
            num = sc.nextInt();
        }
        System.out.println("Soma: " + soma);
        sc.close();
        System.out.println("Programa encerrado.");
    }
}
