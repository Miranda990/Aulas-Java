
package entities;

public class ContaBancaria {

	private String titular;
	private double saldo;
	
	public String getTitular() {
		return titular;
	}
	
	public void setTitular(String titular) {
		this.titular = titular;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public void definirSaldoInicial(double valor) {
		
		if(valor >= 0) {
			saldo = valor;
		}
		
		else {
			System.out.println("Erro! O saldo inicial não pode ser negativo!");
		}
		
	}
	
	public boolean sacar(double valor) {
		
		if (valor > 0 && saldo >= valor) {
			saldo = saldo - valor;
			return true;
		}
		else {
			return false;
		}
	}
	
	public void depositar(double valor) {
		
		if (valor > 0) {
			saldo = saldo + valor;
		}
		else {
			System.out.println("Erro! O depósito precisa ser positivo!");
		}
	}
}
