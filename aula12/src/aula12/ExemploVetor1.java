package aula12;

public class ExemploVetor1 {

	public static void main(String[] args) {
		
		
		int[] valores = {5, 10, 15, 20};
		System.out.println(valores.length - 1);
		
		valores[2] = 99; //alterar o valor da posição do array
 		
		System.out.println(valores[2]);
	
		
		// percorrer o array COM INDICE
		for (int i = 0; i < valores.length; i ++) {
			System.out.println("Posição " + i + ": " + valores[i]);
		}
		
		
		// percorrer o array SEM INDICE
		for (int valor : valores) {
			System.out.println("Valor: " + valor);
		}
		
	}
	
}
