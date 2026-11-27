package front;

import back.produto;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        try {

            File arquivo = new File("produtos.csv");
            Scanner leitor = new Scanner(arquivo);

            System.out.println("===== RELATORIO DE PRODUTOS =====");

            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }

            while (leitor.hasNextLine()) {

                String linha = leitor.nextLine();

                String[] dados = linha.split(",");

                String nome = dados[0];
                int qtd = Integer.parseInt(dados[1]);
                double preco = Double.parseDouble(dados[2]);

                produto produto = new produto(nome, qtd, preco);

                System.out.println("-------------------------");
                System.out.println("Produto: " + produto.getNome());
                System.out.println("Quantidade: " + produto.getQtd());
                System.out.println("Preço: R$ " + produto.getPreco());
            }

            leitor.close();

        } catch (FileNotFoundException e) {

            System.out.println("Erro ao encontrar arquivo: " + e.getMessage());

        }
    }
}
