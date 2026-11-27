
package frontEnd;

import java.util.Scanner;

public class verificaOrdem {

    public static boolean verificarOrdem(int[] numeros) {

        for (int i = 0; i < numeros.length - 1; i++) {

            if (numeros[i] > numeros[i + 1]) {
                return false;
            }
        }

        return true;
    }

    public static void imprimirResultado(boolean resultado) {

        if (resultado) {
            System.out.println("A lista esta em ordem crescente!");
        } else {
            System.out.println("A lista nao esta em ordem crescente!");
        }
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Quantos numeros deseja digitar?");
        int quantidade = entrada.nextInt();

        int[] numeros = new int[quantidade];

        for (int i = 0; i < quantidade; i++) {

            System.out.println("Digite o numero " + (i + 1) + ":");
            numeros[i] = entrada.nextInt();

        }

        boolean resultado = verificarOrdem(numeros);

        imprimirResultado(resultado);

        entrada.close();
    }
}
