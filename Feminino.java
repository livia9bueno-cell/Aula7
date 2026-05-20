import java.util.Scanner;

public class Feminino {
  public static void main(String[] args) {
	double peso; 
	
	String categoria; 
	Scanner ler = new Scanner(System.in); 
	
	System.out.println("Informe sua categoria ");
	categoria = ler.next(); 
	System.out.println("Informe seu peso");
	peso = ler.nextDouble(); 
	
	if (peso<=52.2) {
		System.out.println("peso palha");
	}else if (peso>=52.3 && peso <=56.7) {
		System.out.println("Peso mosca");
	}else if (peso>=56.8 && peso<=61.2) {
		System.out.println("Peso galo");
	}else if (peso>=61.2) {
		System.out.println("Peso pena");
	}
    {
	  System.out.println("erro");
  
  
	}

    }
}

