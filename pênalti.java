import java.util.Random;
import java.util.Scanner;

public class pênalti {
     public static void main(String[] args) {
	Random aleo = new Random ();
	int cantoj; 
	int cantog;
	Scanner ler = new Scanner(System.in); 
	

	cantog = aleo.nextInt(3)+1;
	
	System.out.println("Escolha o canto para chutar");
	cantoj = ler.nextInt();
	ler.close();
	if (cantog == cantoj) {
		System.out.println("O goleiro defendeu !!!");
	} else {
		System.out.println("Goooooooooooool");
	}
 
     }
}
