
package backEnd;

public class Aluno {

    private String nomeAluno;
    private float[] notas;

    public Aluno() {

    }

    public String getNome() {
        return nomeAluno;
    }

    public void setNome(String novoNome) {
        this.nomeAluno = novoNome;
    }

    public float[] getNotas() {
        return notas;
    }

    public void setNotas(float[] notasNova) {
        this.notas = notasNova;
    }

    public float calculaMedia() {

        float soma = 0;

        for (float nota : notas) {
            soma += nota;
        }

        return soma / notas.length;
    }
}
