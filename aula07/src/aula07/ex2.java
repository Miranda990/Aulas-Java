package aula07;

import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Escolha quantos números você quer fazer a média? \n");
		System.out.print("(2)-(3)-(4)-(5) \n");
		double escolha = entrada.nextDouble();
		
		
		if(escolha == 2) {
			System.out.print("Coloque 1° num: \n");
		 	double num = entrada.nextDouble();
		 	System.out.print("Coloque 2° num: \n");
		 	double num2 = entrada.nextDouble();
		 	
		 	double res = media(num, num2);
		 	System.out.print("Sua média: \n" + res);
		
		}
		else if(escolha == 3) {
			System.out.print("Coloque 1° num: \n");
		 	double num = entrada.nextDouble();
		 	System.out.print("Coloque 2° num: \n");
		 	double num2 = entrada.nextDouble();	
		 	System.out.print("Coloque 3° num: \n");
		 	double num3 = entrada.nextDouble();
		 	
		 	double res = media3(num, num2, num3);
		 	System.out.print("Sua média: \n" + res);
		
		}
		
		else if(escolha == 4) {
			System.out.print("Coloque 1° num: \n");
		 	double num = entrada.nextDouble();
		 	System.out.print("Coloque 2° num: \n");
		 	double num2 = entrada.nextDouble();	
		 	System.out.print("Coloque 3° num: \n");
		 	double num3 = entrada.nextDouble();
		 	System.out.print("Coloque 4° num");
		 	double num4 = entrada.nextDouble();
		 	
		 	double res = media4(num, num2, num3, num4);
		 	System.out.print("Sua média: \n" + res);
		
		}
		
		else if (escolha == 5) {
			System.out.print("Coloque 1° num: \n");
		 	double num = entrada.nextDouble();
		 	System.out.print("Coloque 2° num: \n");
		 	double num2 = entrada.nextDouble();	
		 	System.out.print("Coloque 3° num: \n");
		 	double num3 = entrada.nextDouble();
		 	System.out.print("Coloque 4° num: \n");
		 	double num4 = entrada.nextDouble();
		 	System.out.print("Coloque 5° num: \n");
		 	double num5 = entrada.nextDouble();
		 	
		 	double res = media5(num, num2, num3, num4, num5);
		 	System.out.print("Sua média: \n" + res);
		
		}
		
		else {
			System.out.print("O programa só trabalha de 2 a 5 números!"
					+ "Volte ao Início!");
			
		}
		
	}
	
		public static double media (double num , double num2) {
			return (num + num2) / 2;
	}
		public static double media3 (double num , double num2 , double num3) {
			return (num + num2 + num3) / 3;
	}
		public static double media4 (double num , double num2 , double num3 , double num4) {
			return (num + num2 + num3 + num4) / 4;
	}
		public static double media5 (double num , double num2 , double num3 , double num4 , double num5) {
			return (num + num2 + num3 + num4 + num5) / 5;
		}

}
