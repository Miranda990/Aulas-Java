package aula12;

import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
	
	
	System.out.print("Quantos números você quer dentro do Vetor? \n");
	int n = entrada.nextInt();
	
	int[] numeros = new int[n];
	
		
		for(int i=0; i<n; i++) {
			System.out.print("Coloque um num: \n");
			numeros[i] = entrada.nextInt();
			
				
		}
		
		for(int i=0;i<n; i++) {
			if(numeros[i] < 0) {
				System.out.print("Esse número é negativo: " + numeros[i] + "\n");
			}
			else {
				System.out.print("Seu número(Positivo ou Zero): " + numeros[i] + "\n");
			}
		}
	

	}

}
