package conta;

import java.util.Scanner;


public class program {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		
		System.out.print("Coloque o nome do primeiro proprietário de conta: \n");
		String nome1 = entrada.next();
		System.out.print("Coloque o nome do segundo proprietátio de conta: \n");
		String nome2 = entrada.next();
		
		
		System.out.print("Coloque o saldo da primeira conta: \n");
		double saldo1 = entrada.nextDouble();
		System.out.print("Coloque o saldo da segunda conta: \n");
		double saldo2 = entrada.nextDouble();
		
		

		System.out.print("---------------*CONTAS EXISTENTES*---------------\n");
		System.out.print("Conta 1: " + nome1 + ". Saldo de: " + saldo1 + "R$ \n");
		System.out.print("Conta 2: " + nome2 + ". Saldo de: " + saldo2 + "R$ \n");
		System.out.print("-------------------------------------------------\n");
		
		
		
		if(saldo1 >= 150.00) {
		double conta1 = (saldo1 - 150.00);
			System.out.println("O saldo atual de: " + nome1 + " é: " + conta1 + "R$");
		}
		else {
			System.out.println("Saldo Insuficiente!");
		}
		
		double conta2 = (saldo2 + 200.00);
		
		System.out.println("O saldo atual de: " + nome2 + " é: " + conta2 + "R$");
		
	}

}




/*
Se o banco tivesse 500 contas, o código iria ficar enorme, 
além de ser necessário criar varias variaveis para guardas os dados.
*/