import java.util.Scanner;

public class Exercicio18 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        double comprimento = sc.nextDouble();
        double altura = sc.nextDouble();

        // Cálculos
        double area = comprimento * altura;        
        double qtdAzulejos = area * 9;             
        double valorTotal = qtdAzulejos * 12.50;   

        
        System.out.printf("Valor gasto: R$ %.2f%n", valorTotal);

        sc.close();
    }
}
