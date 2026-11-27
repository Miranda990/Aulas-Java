package app;

import java.util.Locale;


import java.util.Scanner;

import entities.Retangulo;

public class teste {

	public static void main(String[] args) {
		
		
		Locale.setDefault(Locale.US);
		
		Scanner sc =  new Scanner(System.in);
		
		Retangulo r1, r2;
		
		r1 = new Retangulo();
		r2 = new Retangulo();

		System.out.print("Largura e Altura do Retangulo 1: \n");
		r1.largura = sc.nextDouble();
		r1.altura = sc.nextDouble();
		
		System.out.print("Largura e Altura do Retangulo 2: \n");
		r2 = largura = sc.nextDouble();
		r2 = altura = sc.nextDouble();
		
		
		
		double perimetroR1 = 2 * (larguraR1 + alturaR1);
		
		double areaR2 = larguraR2 * alturaR2;
		double perimetroR2 = 2 * (larguraR2 + alturaR2);
		
		
		
		
		System.out.print("Area R1 -> " + r1.area() + "\n");
		System.out.print("Perimetro R1 -> " + r1.perimetro() + "\n");
		System.out.print("Area R2 -> " + r2.area() + "\n");
		System.out.print("Perimetro R2 -> " + r2.perimetro() + "\n");
		
		
		sc.close();
	
	}

}
