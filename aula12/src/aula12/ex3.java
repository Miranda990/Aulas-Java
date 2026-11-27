package aula12;
import java.util.Scanner;

public class ex3 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Quantos números você vai digitar? \n");
		int n = entrada.nextInt();
		
		int[] numeros = new int[n];
		
		int quantidadePares = 0;
		
		for(int i=0; i<n; i++) {
			System.out.print("Coloque aqui um número: \n");
			numeros[i] = entrada.nextInt();
		}
		
		for(int i=0; i<n; i++) {
			if(numeros[i] % 2 == 0) {
				System.out.print("Numeros Pares: " + numeros[i] + "\n");
				quantidadePares++;
			}
			else {
				System.out.print("Numeros Impares: " + numeros[i] + "\n");
			}
		}
		
		System.out.print("Quantidade de Pares = " + quantidadePares + "\n");
		
		
	}

}
