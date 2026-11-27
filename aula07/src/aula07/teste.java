package aula07;

import java.util.Scanner;

public class teste {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Escolha uma opção (1)-(2)-(3): \n");
		int opcao = entrada.nextInt();
		
		switch(opcao) {
		case 1:
			System.out.print("Oi");
		case 2:
			System.out.print("Blzzz");
		case 3:
			System.out.print("Tudo bem?");
		}
	}

}
