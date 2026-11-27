package aula07;

import java.util.Scanner;

public class ex3 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Escolha uma Operação Matemática \n");
		System.out.print("(1) - Soma \n");
		System.out.print("(2) - Subtração \n");
		System.out.print("(3) - Multiplicação \n");
		System.out.print("(4) - Divisão \n");
		
		int opcao = entrada.nextInt();
		
		int num;
		int num2;

		
		switch(opcao) {
		
		case 1:
			System.out.print("Digite seu primeiro Número: \n");
				num = entrada.nextInt();
			System.out.print("Digite seu segundo Número: \n");
				num2 = entrada.nextInt();
			
				int soma = soma(num , num2);
			System.out.print("Sua soma é: " + soma);
				break;
			
		case 2:
			System.out.print("Digite seu primeiro Número: \n");
				num = entrada.nextInt();
			System.out.print("Digite seu segundo Número: \n");
				num2 = entrada.nextInt();
				
				int sub = sub(num , num2);
			System.out.print("Sua subtração é: " + sub);
				break;
				
		case 3:
			System.out.print("Digite seu primeiro Número: \n");
				num = entrada.nextInt();
			System.out.print("Digite seu segundo Número: \n");
				num2 = entrada.nextInt();
				
				int mult = mult(num, num2);
			System.out.print("Sua multiplicação é: " + mult);
				break;
				
		case 4:
			System.out.print("Digite seu primeiro Número: \n");
				num = entrada.nextInt();
			System.out.print("Digite seu segundo Número: \n");
				num2 = entrada.nextInt();
				
				int div = div(num, num2);
			System.out.print("Sua divisão é: " + div);
				break;
			
		}
		
	}
			public static int soma(int num, int num2) {
				return num + num2;
			}
			public static int sub(int num,  int num2) {
				return num - num2;
			}
			public static int mult(int num, int num2) {
				return num * num2;
			}
			public static int div(int num, int num2) {
				return num / num2;
			}

}
