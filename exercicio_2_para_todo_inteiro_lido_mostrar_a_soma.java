import java.util.Scanner;

public class exercicio_2_para_todo_inteiro_lido_mostrar_a_soma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Quer digitar quantos números inteiros: ");
        int n = sc.nextInt();
        int soma = 0;
        for(int i = 1; i <= n; i++) {
            System.out.println("Digite o " + i + "º número inteiro: ");
            int num = sc.nextInt();
            soma = soma + num;
        }

        System.out.println("Soma: " + soma);
        sc.close();
        System.out.println("Programa encerrado.");
        
    }
}
