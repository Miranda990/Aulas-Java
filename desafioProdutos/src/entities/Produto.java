
package entities;

public class Produto {

    private String produto;
    private int quantidade;
    private double preco;
    private double valorTotal;

    public Produto(String produto, int quantidade, double preco) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public void calcularValorTotal() {
        valorTotal = quantidade * preco;
    }

    public String toCSV() {
        return produto + "," + quantidade + "," + preco + "," + valorTotal;
    }
}
