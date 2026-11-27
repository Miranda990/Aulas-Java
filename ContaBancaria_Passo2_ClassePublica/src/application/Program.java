package application;

import java.util.Scanner;

import entities.ContaBancaria;


public class Program{
	
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		ContaBancaria c1 = new ContaBancaria();
		
		System.out.println("Nome do Titular: ");
		c1.titular = entrada.nextLine();
		
		System.out.println("Saldo Inicial: ");
		c1.saldo = entrada.nextDouble();
		
		System.out.println("---------------------------------");
		
		
		boolean sucesso = c1.sacar(150.0);
		
		if(sucesso) {
			System.out.println("Saque de R$ 150 realizado!");
		}
		
		else {
			System.out.println("Saldo insuficiente para o saque!");
		}
		
		c1.depositar(200.0);
		
		System.out.println("Titular: " + c1.titular);
		System.out.println("Saldo atual: R$ " + c1.saldo);
		
		System.out.println("---------------------------------");
		
		c1.saldo = -500.0;
		
		System.out.println("Saldo após alteração direta: R$ " + c1.saldo);
		
		entrada.close();
	}
}