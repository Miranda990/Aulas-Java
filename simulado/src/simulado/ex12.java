package simulado;

import java.util.Scanner;

public class ex12 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite seu nome aqui: \n");
		String nome = entrada.nextLine();
		
		System.out.print("Digite seu salário aqui: \n");
		int sal = entrada.nextInt();
		
		if(sal <= 645) {
			System.out.print("Até 1 Salário!");
		}
		else if(sal > 645 && sal <=1935) {
			System.out.print("Até 3 salários!");
		}
		else if(sal > 1935 && sal < 3225) {
			System.out.print("Até 5 salários!");
		}
		else if(sal >= 3225) {
			System.out.print("Acima de 5 salários!");
		}
	}

}
