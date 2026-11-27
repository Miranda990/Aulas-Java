package simulado;

import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
				
			System.out.print("Coloque o nome da 1a Pessoa: \n");
			String nome1 = entrada.nextLine();
		
			System.out.print("Coloque a idade da 1a Pessoa: \n");
			int idd1 = entrada.nextInt();
			entrada.nextLine();
		
			System.out.print("Coloque o nome da 2a Pessoa: \n");
			String nome2 = entrada.nextLine();
		
			System.out.print("Coloque a idade da 2a Pessoa: \n");
			int idd2 = entrada.nextInt();
			entrada.nextLine();
		
			System.out.print("Coloque o nome da 3a Pessoa: \n");
			String nome3 = entrada.nextLine();
		
			System.out.print("Coloque a idade da 3a Pessoa: \n");
			int idd3 = entrada.nextInt();
			entrada.nextLine();
		
			System.out.print("Coloque o nome da 4a Pessoa: \n");
			String nome4 = entrada.nextLine();
		
			System.out.print("Coloque a idade da 4a Pessoa: \n");
			int idd4 = entrada.nextInt();
			entrada.nextLine();
		
			System.out.print("Coloque o nome da 5a Pessoa: \n");
			String nome5 = entrada.next();
			
			System.out.print("Coloque a idade da 5a Pessoa: \n");
			int idd5 = entrada.nextInt();
			entrada.nextLine();
		
		
		if(idd1 > idd2 && idd1 > idd3 && idd1 > idd4 && idd1 > idd5) {
			System.out.print(nome1 +"É mais velho(a) que todos! Com " + idd1 + " anos!");
		}
		else if(idd2 > idd1 && idd2 > idd3 && idd2 > idd4 && idd2 > idd5) {
			System.out.print(nome2 +"É mais velho(a) que todos! Com " + idd2 + " anos!");
		}
		else if(idd3 > idd1 && idd3 > idd2 && idd3 > idd4 && idd3 > idd5) {
			System.out.print(nome3 +"É mais velho(a) que todos! Com " + idd3 + " anos!");
		}
		else if(idd4 > idd1 && idd4 > idd2 && idd4 > idd3 && idd4 > idd5) {
			System.out.print(nome4 +"É mais velho(a) que todos! Com " + idd4 + " anos!");
		}
		else if(idd5 > idd1 && idd5 > idd2 && idd5 > idd3 && idd5 > idd4) {
			System.out.print(nome5 +" É mais velho(a) que todos! Com " + idd5 + " anos!");
		}
		else {
			System.out.print("Empate ou fora de Escopo!");
		}
	}

}
