package aula07;

import java.util.Scanner;

public class ex8 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite as três notas:");
		double nota1 = entrada.nextDouble();
		double nota2 = entrada.nextDouble();
		double nota3 = entrada.nextDouble();
		
		System.out.println("Digite a letra (A para aritmética, P para ponderada):");
		char let = entrada.next().toUpperCase().charAt(0); 

		double mediaFinal = calculaMedia(nota1, nota2, nota3, let);
		

		System.out.printf("A média calculada é: %.2f%n", mediaFinal);
		
		entrada.close();
	}
	
	public static double calculaMedia(double n1, double n2, double n3, char tipo) {
		double media = 0;
		
		if (tipo == 'A') {

			media = (n1 + n2 + n3) / 3.0;
		} else if (tipo == 'P') {

			media = (n1 * 5 + n2 * 3 + n3 * 2) / (5 + 3 + 2);
		} else {
			System.out.println("Letra inválida! Retornando 0.");
		}
		
		return media; 
	}

}