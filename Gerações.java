import java.util.Scanner;

public class Gerações {
 public static void main(String[] args) {
	 int nascimento; 
	 Scanner ler = new Scanner(System.in); 
	 
	 System.out.println("gerações");
	 nascimento = ler.nextInt(); 
	 
	if (nascimento>= 1946 && nascimento <= 1964) { 
	System.out.println("Baby Boomers"); 
	} 
	
	else if (nascimento >=1965 && nascimento <=1980) {
		System.out.println("Geração X");
	}
	else if (nascimento >=1981 && nascimento <=1996) {
		System.out.println("Millernnials");
	}
	else if (nascimento >=1997 && nascimento <=2010) { 
		System.out.println("Geração Z");
	}
	else if (nascimento >=2010) {
		System.out.println("Geração Alpha");
	}
	
 } }