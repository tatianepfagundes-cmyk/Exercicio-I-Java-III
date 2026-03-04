import java.util.Scanner; 
 
public class FolhaPagamento { 
 
    public static void main(String[] args) { 
 
        Scanner sc = new Scanner(System.in); 
 
        double salario, impostoRenda, inss, planoSaude, salarioLiquido; 
        double totalFolha = 0; 
        double totalImpostoRenda = 0; 
 
        for (int i = 1; i <= 58; i++) { 
 
            System.out.print("Digite o salario do funcionario " + i + ": "); 
            salario = sc.nextDouble(); 
 
            // Imposto de Renda 
            if (salario <= 1903.98) { 
                impostoRenda = 0; 
            } else if (salario <= 2826.65) { 
                impostoRenda = salario * 0.075; 
            } else if (salario <= 3751.05) { 
                impostoRenda = salario * 0.15; 
            } else if (salario <= 4664.68) { 
                impostoRenda = salario * 0.225; 
            } else { 
                impostoRenda = salario * 0.275; 
            } 
 
            // INSS 
            if (salario <= 1693.72) { 
                inss = salario * 0.08; 
            } else if (salario <= 2822.90) { 
                inss = salario * 0.09; 
            } else { 
                inss = salario * 0.11; 
            } 
 
            // Plano de saúde 
            planoSaude = salario * 0.045; 
 
            // Salário líquido 
            salarioLiquido = salario - impostoRenda - inss - planoSaude; 
 
            System.out.printf("Salario liquido: R$ %.2f\n", salarioLiquido); 
 
            totalFolha += salario; 
            totalImpostoRenda += impostoRenda; 
        } 
 
        System.out.printf("\nTotal da folha de pagamento: R$ %.2f\n", totalFolha); 
        System.out.printf("Total de imposto de renda a recolher: R$ %.2f\n", 
totalImpostoRenda); 
 
        sc.close(); 
    } 
}