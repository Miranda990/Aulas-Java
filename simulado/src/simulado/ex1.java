package simulado;

import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {
		
		
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque seu nome: \n");
		String nome = entrada.nextLine();
		
		System.out.print("Coloque seu salário: \n");
		float sal = entrada.nextFloat();
		
		
		float novoSal = salNovo(sal);
		System.out.print("Olá " + nome + "\n" + "Seu salário foi reajustado: " + novoSal);
	}
	
	
	public static float salNovo(float sal) {
		float perc = sal / 10;
		float valorAtual = (perc + sal);
		
		return valorAtual;
	
	
		
	}

}
