package exercicios;

import java.util.Scanner;

public class Ex03Fatorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Digite um número: ");
		int n = sc.nextInt();
		
		System.out.println(calculoFatorial(n));
		sc.close();
	}
		
	public static int calculoFatorial(int n) {
		int fat = 1;
		for (int i = 1; i <= n; i++) {
			fat *= i;
		}
		return fat;
	}

}
