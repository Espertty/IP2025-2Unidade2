import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int qtdLata = sc.nextInt();      
        int qtd600 = sc.nextInt();       
        int qtd2L = sc.nextInt();        

        
        int totalMl = (qtdLata * 350) + (qtd600 * 600) + (qtd2L * 2000);

        
        double totalLitros = totalMl / 1000.0;

        
        System.out.printf("Total de litros: %.2f%n", totalLitros);

        sc.close();
    }
}
