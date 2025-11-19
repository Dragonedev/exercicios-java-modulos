package exercicios;

import java.util.Scanner;

public class Ex01CalculadoraSimples {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite um número: ");
		double n1 = sc.nextDouble();
		System.out.println("Digite outro número: ");
		double n2 = sc.nextDouble();

		System.out.println(soma(n1, n2));
		System.out.println(subtracao(n1, n2));
		System.out.println(multiplicacao(n1, n2));
		System.out.println(divisao(n1, n2));

		sc.close();
	}

	public static double soma(double n1, double n2) {
		return n1 + n2;
	}

	public static double subtracao(double n1, double n2) {
		return n1 - n2;
	}

	public static double multiplicacao(double n1, double n2) {
		return n1 * n2;
	}

	public static double divisao(double n1, double n2) {
		if (n2 == 0) {
			System.out.println("Não é possível realizar divisão por zero!");
			return 0;
		}
		return n1 / n2;
	}

}
