package Atividade;

import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
	 Scanner teclado = new Scanner(System.in);
	 
	 System.out.print("digite o número A: ");
	 double a = teclado.nextDouble();
	 
	 System.out.print("digite o número B: ");
	 double b = teclado.nextDouble();
	 
	 System.out.print("digite o número C: ");
	 double c = teclado.nextDouble();
	 
	 if ((a + b) > c && ((a + c) > b) && ((b + c) > a)) {
		if ( a == b && b == c) {
			System.out.println("Resultado: Triângulo Equilátero");
		}
		else if (a == b || a == c || b == c) {
			System.out.println("Resultado: Triângulo Isósceles!");
		}
		else {
			System.out.println("Resultado: Triângulo Escaleno!");
		}
	 } else {
		 System.out.println("Erro: esses números não formam um triangulo.");
	 }
	 
	 teclado.close();
 }
}
