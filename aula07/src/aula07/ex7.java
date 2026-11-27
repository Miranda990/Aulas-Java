package aula07;

import java.util.Scanner;

public class ex7 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque o Valor Antigo Aqui: \n");
		int ant = entrada.nextInt();
		System.out.print("Coloque o Valor Atual Aqui: \n");
		int nov = entrada.nextInt();
		
		
		float resul = resultado(ant, nov);
		System.out.print("Seu percentual: " + resul);
				
	}
	
	public static float resultado(float ant, float nov) {
		
				float dif = nov - ant;
				float perc = (dif / ant) * 100;
				
				return perc;
	}
		
		
		

		

}
