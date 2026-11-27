package aula12;

import java.util.Scanner;

public class ex4 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Quantos números você vai digitar? \n");
		int n = entrada.nextInt();
		
		float[] numeros = new float[n];
		
		for(int i = 0; i < n; i++) {
			System.out.print("Digite um número: \n");
			numeros[i] = entrada.nextFloat();
		}
		
		float maior = numeros[0];
		int posicaoMaior = 0;
		
		for(int i = 0; i < n; i++) {
			if(numeros[i] > maior) {
				maior = numeros[i];
				posicaoMaior = i;
			}
		}
		
		System.out.println("MAIOR VALOR = " + maior);
		System.out.println("POSICAO DO MAIOR VALOR = " + posicaoMaior);
		
		entrada.close();
	}
}