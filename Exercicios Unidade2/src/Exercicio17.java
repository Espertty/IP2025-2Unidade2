import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        String nome = sc.nextLine();         
        int horasTrabalhadas = sc.nextInt(); 
        int dependentes = sc.nextInt();      

        
        double valorHora = 10.0;
        double valorDependente = 60.0;

        
        double salarioTrabalho = horasTrabalhadas * valorHora;
        double salarioFamilia = dependentes * valorDependente;
        double salarioBruto = salarioTrabalho + salarioFamilia;

        
        double descontoINSS = salarioTrabalho * 0.085;
        double descontoIR = salarioTrabalho * 0.05;

        double salarioLiquido = salarioBruto - (descontoINSS + descontoIR);

        
        System.out.println("Nome: " + nome);
        System.out.printf("Salário Bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Salário Líquido: R$ %.2f%n", salarioLiquido);

        sc.close();
    }
}
