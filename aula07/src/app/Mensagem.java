package app;

public class Mensagem {

	public static void main(String[] args) {
		
		saudacao();
		
		saudacaoPersonalizada("FATEC");
		
	}
	
		public static void saudacao(){
			
			System.out.println("Exemplo de Subrotina");
			
		}

		public static void saudacaoPersonalizada(String nome) {
			System.out.println("Olá " + nome);
		}
		
}
