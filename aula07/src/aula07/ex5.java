package aula07;

import java.util.Scanner;

public class ex5 {

	public static void main(String[] args) {

		
	Scanner entrada = new Scanner(System.in);
	
	System.out.print("Coloque o primeiro Número: \n");
	int num = entrada.nextInt();
	System.out.print("Coloque o segundo Número: \n");
	int num2 = entrada.nextInt();
	
	
	int volta = soma(num, num2);
	System.out.print("Seu retorno da soma: " + volta);
	
	}
	
	public static int soma(int num, int num2) {	
		int volta = 0;
		
		for(int i=num; i<num2; i++) {
			volta = volta + i;
		}
			
			return volta;
	}

}		
