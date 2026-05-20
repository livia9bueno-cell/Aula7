import java.util.Scanner;

public class personagem {
   public static void main(String[] args) {
	String nome; 
	int classificacao; 
	Scanner ler = new Scanner(System.in); 
	
	System.out.println("Digite o nome do personagem");
	nome = ler.next(); 
	
    System.out.println("Digite o poder entre 1 a 100");
    classificacao = ler.nextInt(); 
	
	if (classificacao >= 1 && classificacao <= 20) { 
		System.out.println("Seu personagem" +nome+ "Classificado como Inciciante");
	}
	else if (classificacao <= 21 && classificacao <=50) {
		System.out.println("Seu personagem" +nome+ "Classificado como Guerreiro");
	}
	else if (classificacao >= 51 && classificacao <= 80) {
		System.out.println("Seu personagem" +nome+ "Classificado como Elite");
	}
	else if (classificacao >=81 && classificacao <= 100) { 
		System.out.println("Seu personagem" +nome+ "Classificado como Lendário");
	}
}
}
