package aula07;

import java.util.Scanner;

public class ex4 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque um Número \n");
		int num = entrada.nextInt();
		
		
		if(num >= 0) {
			int pos = pos(num);
			System.out.print("É positivo: " + pos);
		}
		else {
			int neg = neg(num);
			System.out.print("É negativo: " + neg);
		}
		
		
	}

	public static int pos(int num ){
		return 1;
	}
	public static int neg(int num) {
		return 0;
	}
}
