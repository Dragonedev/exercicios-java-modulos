package exercicios;

import java.util.Scanner;

public class Ex05MaiorMenor {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] listaNumeros;

		System.out.print("Digite a quantidade de número da lista: ");
		int qtd_numLista = sc.nextInt();

		listaNumeros = new int[qtd_numLista];

		lerVetor(listaNumeros, sc);
		System.out.println("Maior: " + verificarMaior(listaNumeros));
		System.out.println("Menor: " + verificarMenor(listaNumeros));
		sc.close();
	}

	public static int[] lerVetor(int[] vet, Scanner sc) {
		for (int i = 0; i < vet.length; i++) {
			System.out.print("[" + (i + 1) + "] Digite o número: ");
			vet[i] = sc.nextInt();
		}
		return vet;
	}

	public static int verificarMaior(int[] vet) {
		int maior = vet[0];
		for (int i = 0; i < vet.length; i++) {
			if (vet[i] > maior) {
				maior = vet[i];
			}
		}
		return maior;
	}

	public static int verificarMenor(int[] vet) {
		int menor = vet[0];
		for (int i = 0; i < vet.length; i++) {
			if (vet[i] < menor) {
				menor = vet[i];
			}
		}
		return menor;
	}

}
