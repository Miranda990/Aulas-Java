package application;

import entities.Produto;
import java.io.*;
import java.util.Scanner;


public class Main {
  
    public static void main(String[] args) {
    	
    	File arquivo = new File("origem.csv");

    	Scanner entrada = new Scanner(System.in);
    	
    	

    	try {
    		
    		int qtProdutos = 0;
    		
        	
        	try(Scanner contador = new Scanner(arquivo)){
        		while(contador.hasNextLine()) {
        			String linha = contador.nextLine();
        			
        			if (!linha.trim().isEmpty()) {
        				qtProdutos++;
        			}
        		}
        	}
        	
        	
        	Produto[] produtos = new Produto[qtProdutos];
        	
   
    	try(Scanner leitor = new Scanner(arquivo)){
    		
    		int i = 0;
    		
    		while(leitor.hasNextLine()) {
    			
    			String linha = leitor.nextLine();
    			
    			if(linha.trim().isEmpty()) {
    				continue;
    			}
    			
    			String[] dados = linha.split(",");
    			
    			String nome = dados[0];
    			int quantidade = Integer.parseInt(dados[1]);
    			double preco = Double.parseDouble(dados[2]);
    			
    			Produto p = new Produto(nome, quantidade, preco);
    			
    			
    			p.calcularValorTotal();
    			
    			produtos[i] = p;
    			
    			i++;
    		}
    	}
    	
    	try(BufferedWriter escritor =
    			new BufferedWriter(new FileWriter("novoArquivo.csv"))){
    		
    		
    		for(Produto p : produtos) {
    			
    			escritor.write(p.toCSV());
    			escritor.newLine();
    			
    		}
    	}
    	
    	System.out.println("Arquivo gerado com sucesso!");
    		
    }catch(IOException e) {
    
    	System.out.println("Erro detectado: " + e.getMessage());
    	
     }          
        
    }
}