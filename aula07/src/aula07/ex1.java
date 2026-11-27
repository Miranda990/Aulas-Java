package aula07;

import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque 1° num: \n");
		double num = entrada.nextInt();
		System.out.print("Coloque 2° num: \n");
		double num2 = entrada.nextInt();
		double resultado = media(num, num2);
		
		System.out.print("Sua média é: " + resultado);
		
	}
	
		public static double media (double num , double num2) {
			return (num + num2) / 2;
	}

}
