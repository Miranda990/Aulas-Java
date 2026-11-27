package app;

import java.util.Scanner;
public class Program {

	public static void main(String[] args) {

		
		Scanner entrada = new Scanner(System.in);
		
		String nome1;
		String nome2;
		double preco1 = 0;
		double preco2 = 0;
		int qtProduto1 = 0;
		int qtProduto2 = 0;
		
		System.out.println("Qual o nome do produto ¹: ");
		nome1 = entrada.nextLine();
		
		System.out.println("Qual o nome do produto ²: ");
		nome2 = entrada.nextLine();
		
		System.out.println("Qual o preço do produto 1?: ");
		preco1 = entrada.nextDouble();
		
		System.out.println("Qual o preço do produto 2?: ");
		preco2 = entrada.nextDouble();
		
		System.out.println("Qual a quantidade do Produto 1?: ");
		qtProduto1 = entrada.nextInt();
		
		System.out.println("Qual a quantidade do Produto 2?: ");
		qtProduto2 = entrada.nextInt();
		
		
		
		if(qtProduto1 >= 3) {
			qtProduto1 -=  3;
			System.out.println("Ocorreram 3 vendas do produto " + nome1 + "!");
		}
		else {
			System.out.println("Não há produtos suficientes para a venda!");
		}
		
		qtProduto2 += 5;
		
		
		System.out.println("--------CONSULTA AO ESTOQUE--------");
		System.out.println("-----------------------------------");
		System.out.println("O produto " + nome1 + " custa " + preco1 + ". Quantidade Total " + qtProduto1);
		System.out.println("O produto " + nome2 + " custa " + preco2 + ". Quantidade Total " + qtProduto2);
		
		
	}

}
