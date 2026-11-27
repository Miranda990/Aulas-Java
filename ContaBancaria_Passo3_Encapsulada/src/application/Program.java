
package application;

import java.util.Scanner;

import entities.ContaBancaria;

public class Program {

    public static void main(String[] args) {

       Scanner entrada = new Scanner(System.in);
       
       ContaBancaria c1 = new ContaBancaria();
       
       System.out.println("Nome do Titular: ");
       String nome = entrada.nextLine();
       
       c1.setTitular(nome);
       
       System.out.println("Saldo Inicial: ");
       double saldoInicial = entrada.nextDouble();
       
       c1.definirSaldoInicial(saldoInicial);
       
       System.out.println("--------------------------------------");
       
       boolean sucesso = c1.sacar(150.0);
       
       if (sucesso) {
    	   System.out.println("Saque realizado com sucesso!");
       }
       else {
    	   System.out.println("Não foi possível realizar o saque!");
       }
       
       System.out.println("Saldo Atual: R$ " + c1.getSaldo());
       
       c1.depositar(200.0);
    
       System.out.println("Saldo após depósito: R$ " + c1.getSaldo());
       
       System.out.println("--------------------------------------");

       
       double valorSaque = c1.getSaldo() + 100.0;
       
       sucesso = c1.sacar(valorSaque);
       
       if(sucesso) {
    	   System.out.println("Saque realizado!");
       }
       else {
    	   System.out.println("Falha! Saldo Insuficiente!");
       }
       
       System.out.println("Saldo Final: R$ " + c1.getSaldo());
       
       entrada.close();
    }
}



