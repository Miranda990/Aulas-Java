package aula12;

import java.util.Arrays;

public class ExemploVetorOperacoesComuns {

	public static void main(String[] args) {

		int[] numeros = {5, 3, 8, 1, 9};
		
		// somar todos os elementos
		int soma = 0;
		for (int i : numeros) {
			soma += 1;
		}
		System.out.println("Soma: " + soma);
		
		
		// encontrar o maior valor
		int maior = numeros[0];
		for (int n : numeros) {
			if(n > maior) {
				maior = n;
			}
		}
		
		System.out.println("Maior: " + maior);
		
		
		// ordenar o vetpr
		Arrays.sort(numeros);
		System.out.println(Arrays.toString(numeros));

		
		// VETOR TAMANHO DINAMICO
		int[] original = {1, 2, 3};
		int[] copia = Arrays.copyOf(original, 5);
		System.out.print(Arrays.toString(copia));
	}

}
