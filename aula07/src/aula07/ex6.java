package aula07;

import java.util.Scanner;

public class ex6 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Coloque os segundos aqui: \n");
		int seg = entrada.nextInt();
		
		
		String resul = resultado(seg);
		System.out.print("Seu resultado: \n" + resul);
		
	}
	
	public static String resultado(int seg) {
		int hora = seg / 3600;
		int sobraHora = seg % 3600;
		int min = sobraHora / 60;
		int segHora = sobraHora % 60;
		
		return hora + " hora(s) " + min + " minutos e " + segHora + " segundos ";
	}

}
