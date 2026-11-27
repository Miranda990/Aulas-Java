package frontEnd;

import backEnd.Aluno;
import java.util.Scanner;

public class program {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Aluno al = new Aluno();

        System.out.println("Digite o nome do aluno:");
        String aluno = entrada.nextLine();

        al.setNome(aluno);

        float[] notas = new float[3];

        for (int i = 0; i < 3; i++) {

            System.out.println("Digite a nota " + (i + 1) + ":");
            notas[i] = entrada.nextFloat();

        }

        al.setNotas(notas);

        float media = al.calculaMedia();

        System.out.println("Aluno: " + al.getNome());
        System.out.println("Media final: " + media);

        entrada.close();
    }
}
