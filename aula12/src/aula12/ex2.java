package aula12;

import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		float soma = 0;
		
		System.out.print("Coloque quantas notas para fazer a média: \n");
		int nums = entrada.nextInt();
		
		
		float[] numeros = new float[nums];
		
			for(int i=0; i<nums; i++) {
				System.out.print("Coloque sua nota: \n");
				numeros[i] = entrada.nextFloat();
				soma = soma + numeros[i];
			}
			
			for(int i=0; i<nums; i++) {
			
				System.out.print("Valores: " + numeros[i] + "\n");
		
			}
			
			System.out.print("Soma geral: " + soma + "\n");
			float media = soma / nums;
			System.out.print("Media Geral: " + media + "\n");
		
	}

}
