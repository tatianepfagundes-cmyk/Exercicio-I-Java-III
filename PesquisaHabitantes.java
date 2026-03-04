public class PesquisaHabitantes { 
 
    public static void main(String[] args) { 
 
        int idade, maiorIdade = 0, menorIdade = 0; 
        int quantidadeMulheres1500 = 0; 
        int idadeMenorSalario = 0; 
        char sexo, sexoMenorSalario = ' '; 
        double salario; 
        double somaSalarios = 0; 
        double menorSalario = 0; 
        int contador = 0; 
 
        System.out.print("Digite a idade: "); 
        idade = Integer.parseInt(System.console().readLine()); 
 
        while (idade >= 0) { 
 
            System.out.print("Digite o sexo (M/F): "); 
            sexo = System.console().readLine().charAt(0); 
 
            System.out.print("Digite o salario: "); 
            salario = Double.parseDouble(System.console().readLine()); 
 
            // Soma salários 
            somaSalarios += salario; 
            contador++; 
 
            // Maior e menor idade 
            if (contador == 1) { 
                maiorIdade = idade; 
                menorIdade = idade; 
                menorSalario = salario; 
                idadeMenorSalario = idade; 
                sexoMenorSalario = sexo; 
            } else { 
                if (idade > maiorIdade) { 
                    maiorIdade = idade; 
                } 
                if (idade < menorIdade) { 
                    menorIdade = idade; 
                } 
                if (salario < menorSalario) { 
                    menorSalario = salario; 
                    idadeMenorSalario = idade; 
                    sexoMenorSalario = sexo; 
                } 
            } 
 
            // Mulheres com salário até 1500 
            if ((sexo == 'F' || sexo == 'f') && salario <= 1500) { 
                quantidadeMulheres1500++; 
            } 
 
            System.out.print("\nDigite a idade: "); 
            idade = Integer.parseInt(System.console().readLine()); 
        } 
 
        if (contador > 0) { 
            double mediaSalarios = somaSalarios / contador; 
 
            System.out.printf("\nMedia dos salarios: R$ %.2f\n", mediaSalarios); 
            System.out.println("Maior idade: " + maiorIdade); 
            System.out.println("Menor idade: " + menorIdade); 
            System.out.println("Quantidade de mulheres com salario ate R$1500: " + 
quantidadeMulheres1500); 
            System.out.println("Pessoa com menor salario -> Idade: " + idadeMenorSalario + " 
Sexo: " + sexoMenorSalario); 
        } else { 
            System.out.println("Nenhum dado foi informado."); 
        } 
    } 
}