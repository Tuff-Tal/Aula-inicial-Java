package Benson;

import java.util.Scanner;

public class MuyBien {
	
public static void main(String[] args) {
		
		//ENTRADA
		//CRIANDO AS VARIAVEIS
		
		int velocidade, tempo, altura;
		
		Scanner ComoTanMuchacho = new Scanner(System.in); 
			System.out.println("Informe a velocidade do foguete:");
			velocidade = ComoTanMuchacho.nextInt();
			
			System.out.println("Informe o tempo que esse foguete manteve esta velocidade:");
			tempo = ComoTanMuchacho.nextInt();
			ComoTanMuchacho.close();
		
		//PROCESSAMENTO
		
		altura = velocidade*tempo;
				
				//TERMINOU O PROCESSAMENTO
		
		
		//SAIDA
				System.out.println("A quantidade percorrida pelo foguete faz o mesmo alcançar a altura de:");
				System.out.println(+altura +"m");
	}

}
