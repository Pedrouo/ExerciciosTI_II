package teste;

import java.util.Scanner;

public class ex1 {

	public ex1() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc = new Scanner(System.in);
		
	int num1, num2, soma;
	
	System.out.println("Digite um numero: ");
	num1 = sc.nextInt();
	System.out.println("Digite outro numeros: ");
	num2 = sc.nextInt();

		soma = num1 + num2;
		
		System.out.println("Soma: "+ soma);
	
	}

}
