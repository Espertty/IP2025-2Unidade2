import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        double notaA = sc.nextDouble();
        double notaB = sc.nextDouble();

        
        double pesoA = 3.5;
        double pesoB = 7.5;

        
        double media = (notaA * pesoA + notaB * pesoB) / (pesoA + pesoB);

        
        System.out.println(media);

        sc.close();
    }
}
