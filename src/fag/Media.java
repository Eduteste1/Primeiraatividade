package fag;

import java.util.Scanner;



public class Media {
	
	  public static void main(String[] args) {
		  
		  Scanner scanner = new Scanner(System.in);
		  
		  double n1 = 0;
		  double n2 = 0;
		  double n3 = 0;
		  
		  
		  
		  
		  for(int i = 1; i <= 3; i++) {
			  
			  System.out.println("Digite o nome do aluno");
			  String nome = scanner.nextLine();
			  
			  System.out.println("Digite a primeira nota");
			  n1 = scanner.nextDouble();
			  scanner.nextLine();
			  
			  System.out.println("Digite a segunda nota");
			  n2 = scanner.nextDouble();
			  scanner.nextLine();
			  
			  System.out.println("Digite a terceira nota:");
			  n3 = scanner.nextDouble();
			  scanner.nextLine();
			  
			  double media = calcularMedia(n1, n2, n3);
			  boolean aprovacao = calcularAprovacao(media);
			  exibirResultado(media, aprovacao, nome);
			  
			  
		  }
		  scanner.close();
		  
	  }
	  

	  public static double calcularMedia(double n1, double n2, double n3) {
		  double media = (n1 + n2 + n3) /3;
		  return media;
	}
	  
	  public static boolean calcularAprovacao (double calcularMedia) {
		  if (calcularMedia >=7) {
			  return true;
			}
		  	
		  else {
			  return false;
		  }
		  
	  }
	  public static void exibirResultado(double media, boolean aprovacao, String nome) {
		  System.out.println("O aluno " +nome);
		  
		  System.out.println("Com a media de:" +media);
		  
		  if(aprovacao) {
		  System.out.println("Status :Aprovado ");
		  }
		  else {
			  System.out.println("Status : Reprovado ");
		  }
	}
		                                        
}
