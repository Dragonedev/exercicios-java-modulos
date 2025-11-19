package exercicios;

import java.util.Scanner;

public class Ex06ContadorPares {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] listaNumeros;
		System.out.print("Digite a quantidade de números da lista:  ");
		int qtd_num = sc.nextInt();
		listaNumeros = new int[qtd_num];

		lerVetor(listaNumeros, sc);
		System.out.println("Números pares: " + contarPares(listaNumeros));
		sc.close();
	}

	public static int[] lerVetor(int[] vet, Scanner sc) {
		for (int i = 0; i < vet.length; i++) {
			System.out.print("[" + (i + 1) + "] Digite o número: ");
			vet[i] = sc.nextInt();
		}
		return vet;
	}

	public static int contarPares(int[] vet) {
		int contPar = 0;
		for (int i = 0; i < vet.length; i++) {
			if (vet[i] % 2 == 0) {
				contPar++;
			}
		}
		return contPar;
	}

}
