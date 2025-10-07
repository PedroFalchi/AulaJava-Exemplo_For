package Aula8Repeticao;

import java.util.Scanner;

public class Exemplo_for {

	public static void main(String[] args) {
		System.out.println("Olá, Exemplo1For!");
		System.out.println("Olá, Exemplo1For!");
		System.out.println("Olá, Exemplo1For!");
	
	//i é a var de controle
	for(int i=1 ; i<=5; i=i+1) {
		System.out.println("Antes do For...");
	}
	System.out.println("Depois do For...");
	System.out.println("\n---------\n");
	
	Scanner input = new Scanner(System.in);
	System.out.println("Inicio: ");
	int inicio = input.nextInt();
	System.out.println("Fim: ");
	int fim = input.nextInt();
	
	int i = 0;
	for(int cont=inicio; cont<=fim; cont++) {
		//% é o resto da divisão
		if(cont%2 == 0) {
			//System.out.println("Contador: " + cont)
			i++; //var acumuladora
		}
	}
		

	
	for(int cont=1; cont<=10; cont++) {
		System.out.println("Contador: ");
		}
	}
}