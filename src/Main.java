import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static final double TAXA_IMPOSTO = 0.05;

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a cotação do dólar hoje: ");
        double cotacao = sc.nextDouble();

        System.out.print("Quantos dólares você vai comprar? ");
        double dolares = sc.nextDouble();

        double valorFinal = converterDolar(cotacao, dolares);


        System.out.printf("Valor da conversão: %.2f%n", converterDolar(dolares, cotacao));

        sc.close();
    }


     public static double converterDolar(double dolares, double cotacao) {
        double reais = dolares * cotacao;
        return reais * (1 + TAXA_IMPOSTO);
    }
}
