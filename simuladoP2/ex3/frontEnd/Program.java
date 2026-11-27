
package frontEnd;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        File arquivo = new File("arquivo.txt");

        int contadorLinha = 0;
        int totalPalavras = 0;

        try (Scanner leitor = new Scanner(arquivo)) {

            while (leitor.hasNextLine()) {

                String linha = leitor.nextLine();

                contadorLinha++;

                if (!linha.trim().isEmpty()) {

                    String[] palavras = linha.trim().split("\\s+");

                    totalPalavras += palavras.length;

                }
            }

            double media = 0;

            if (contadorLinha > 0) {
                media = (double) totalPalavras / contadorLinha;
            }

            System.out.println("Quantidade de linhas: " + contadorLinha);
            System.out.println("Total de palavras: " + totalPalavras);
            System.out.println("Media de palavras por linha: " + media);

        } catch (FileNotFoundException e) {

            System.out.println("Erro encontrado: " + e.getMessage());

        }
    }
}
