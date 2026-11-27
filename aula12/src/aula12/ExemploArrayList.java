package aula12;

import java.util.ArrayList;
import java.util.Arrays;

public class ExemploArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> lista =
				new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
		
		// remover o elemento que está na posição 2
		lista.remove(2); // 30
		
		lista.remove(Integer.valueOf(40)); // 40
		
		System.out.println(lista);
		
	} 

}