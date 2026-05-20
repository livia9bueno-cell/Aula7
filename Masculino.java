import java.util.Scanner;

public class Masculino {
  public static void main(String[] args) {
	double peso; 
	
	String categoria; 
	Scanner ler = new Scanner(System.in);
	
	System.out.println("Informe a sua categoria");
	categoria = ler.next(); 
	System.out.println("Informe o seu peso");
	peso = ler.nextDouble(); 
	
	if (peso<=56.7) {
		System.out.println("Peso Mosca");
	}else if (peso>=56.8 && peso<=61.2) {
		System.out.println("Peso galo");
	}else if (peso>=61.3 && peso<=65.8) {
		System.out.println("Peso pena ");
	}else if (peso>=65.9 && peso<=70.3) {
		System.out.println("Peso leve");
	}else if (peso>=70.4 && peso<=77.1) {
		System.out.println("Peso meio-médio");
	}else if (peso>=77.2 && peso<=83.9) {
		System.out.println("Peso médio");
	}else if (peso>=84.0 && peso <=93.0) {
		System.out.println("Peso meio-pesado");
	}else if (peso>=93.0) {
		System.out.println("Peso pesado");
	}
}
  
}
