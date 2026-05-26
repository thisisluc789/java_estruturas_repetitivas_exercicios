import java.util.Locale;
import java.util.Scanner;

public class exercicio_3_converter_celcius_farenheit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        char resposta;
        do{
            System.out.println("Digite a temperatura em Celsius: ");
            double celsius = sc.nextDouble();

            double fahrenheit = (9.0 * celsius / 5.0) + 32.0;

            System.out.printf("Temperatura em Fahrenheit: %.1f%n", fahrenheit);

            System.out.println("Deseja converter outra temperatura? (s/n)");
            resposta = sc.next().charAt(0);

    }       while (resposta == 's' || resposta == 'S');

        sc.close();
        System.out.println("Programa encerrado.");
    }
}