import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        double valorDolares = sc.nextDouble();

        
        double cotacao = sc.nextDouble();

        
        double valorReais = valorDolares * cotacao;

        
        System.out.printf("Valor em reais: R$ %.2f%n", valorReais);

        sc.close();
    }
}
