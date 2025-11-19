package exercicios;

import java.util.Scanner;

public class Ex04Tabuada {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite um número: ");
		int n = sc.nextInt();

		calculoTabuada(n);
		sc.close();
	}

	public static void calculoTabuada(int n) {
		int resultado = 0;
		for (int i = 1; i <= 10; i++) {
			resultado = i * n;
			System.out.println(n + " x " + i + " = " + resultado);

		}
	}

}
