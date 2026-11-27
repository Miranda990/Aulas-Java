package app;

import java.util.Locale;



import java.util.Scanner;

import entities.Retangulo;

public class teste {

	public static void main(String[] args) {
		
		
		
		Locale.setDefault(Locale.US);
		
		Scanner sc =  new Scanner(System.in);
		
		
		

		System.out.print("Largura e Altura do Retangulo 1: \n");
		double largura = sc.nextDouble();
		double altura = sc.nextDouble();
		
		Retangulo r1 = new Retangulo();
		r1.setAltura(altura);
		r1.setLargura(largura);
		
		
//		double perimetroR1 = 2 * (larguraR1 + alturaR1);
//		
//		double areaR2 = larguraR2 * alturaR2;
//		double perimetroR2 = 2 * (larguraR2 + alturaR2);
		
		
		
		
		System.out.print("Area R1 -> " + r1.area() + "\n");
		System.out.print("Perimetro R1 -> " + r1.perimetro() + "\n");
		
		r1.setLargura(-15.0);
		System.out.print("Largura Inválida : " + r1.getLargura());
//		System.out.print("Area R2 -> " + r2.area() + "\n");
//		System.out.print("Perimetro R2 -> " + r2.perimetro() + "\n");
		
		
		sc.close();
	
	}

}
