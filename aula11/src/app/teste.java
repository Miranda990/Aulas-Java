package app;

import java.util.Locale;
import java.util.Scanner;

public class teste {

	public static void main(String[] args) {
		
		
		Locale.setDefault(Locale.US);
		
		Scanner sc =  new Scanner(System.in);
		
		double larguraR1, alturaR1;
		double larguraR2, alturaR2;
		
		
		System.out.print("Largura e Altura do Retangulo 1: \n");
		larguraR1 = sc.nextDouble();
		alturaR1 = sc.nextDouble();
		
		System.out.print("Largura e Altura do Retangulo 2: \n");
		larguraR2 = sc.nextDouble();
		alturaR2 = sc.nextDouble();
		
		
		
		double areaR1 = larguraR1 * alturaR1;
		double perimetroR1 = 2 * (larguraR1 + alturaR1);
		
		double areaR2 = larguraR2 * alturaR2;
		double perimetroR2 = 2 * (larguraR2 + alturaR2);
		
		
		
		
		System.out.print("Area R1 -> " + areaR1 + "\n");
		System.out.print("Perimetro R1 -> " + perimetroR1 + "\n");
		System.out.print("Area R2 -> " + areaR2 + "\n");
		System.out.print("Perimetro R2 -> " + perimetroR2 + "\n");
		
		
		sc.close();
	
	}

}
