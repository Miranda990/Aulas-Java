package simulado;

import java.util.Scanner;

public class ex11 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque quantos números você quer colocar: \n");
		int n = entrada.nextInt();
		
		int[] numeros = new int[n];
		
		for(int i = 0; i < n; i++) {
			System.out.print("Coloque um número: \n");
			numeros[i] = entrada.nextInt();
		}
		
		verificar(numeros);
		
		entrada.close();
	}
	
	public static void verificar(int[] numeros) {
		for(int i = 0; i < numeros.length - 1; i++) {
			if(numeros[i] < numeros[i + 1]) {
				System.out.println("O número " + numeros[i] + " é menor que o próximo (" + numeros[i + 1] + ")");			
			}
		}
	}
}