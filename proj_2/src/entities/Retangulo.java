package entities;

public class Retangulo {
	double largura;
	double altura;
	
	public double area() {
		return largura * altura;
	}
	
	
	public double perimetro() {
		return 2 * (largura + altura);
	}
}
