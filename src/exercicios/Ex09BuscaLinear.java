package exercicios;

import java.util.Scanner;

public class Ex09BuscaLinear {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] vetor;

		System.out.println("Digite o tamanho do vetor: ");
		int tamanho = sc.nextInt();
		vetor = new int[tamanho];

		lerVetor(vetor, sc);
		procurarNumero(vetor,sc);
	}

	public static int[] lerVetor(int[] vet, Scanner sc) {
		for (int i = 0; i < vet.length; i++) {
			System.out.print("[" + (i + 1) + "] Digite o número: ");
			vet[i] = sc.nextInt();
		}
		return vet;
	}

	public static void procurarNumero(int[] vet, Scanner sc) {
		System.out.println("Procure um número no vetor: ");
		int numero = sc.nextInt();
		boolean encontrado = false;
		for (int i = 0; i < vet.length; i++) {
			if (numero == vet[i]) {
				encontrado = true;
				System.out.println("Número encontrado");
				break;
			}
		}
		if (!encontrado) {
			System.out.println("Número não encontrado");
		}
	}
}
