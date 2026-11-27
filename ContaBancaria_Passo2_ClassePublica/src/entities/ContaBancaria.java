package entities;

public class ContaBancaria {

	public String titular;
	public double saldo;
	
	
	public boolean sacar(double valor) {
		
		if(saldo >= valor) {
			saldo = saldo - valor;
			return true;
		}
		else {
			return false;
		}
	}
	
	public void depositar(double valor) {
		
		saldo = saldo + valor;
		
	}
    
}
