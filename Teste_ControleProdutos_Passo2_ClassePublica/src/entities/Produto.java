package entities;

public class Produto {

	String nome;
	double preco;
	int qtd;
		
		
	public boolean vender(int qtd) {
		if(this.qtd >= qtd) {
			this.qtd -= qtd;
			return true;
		}
		
		else {
			return false;
		}
	}
	
	public void adicionarEstoque(int qtd) {
		this.qtd += qtd;
	}
}

