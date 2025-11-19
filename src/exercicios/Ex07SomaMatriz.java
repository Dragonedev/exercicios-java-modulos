package exercicios;

import java.util.Scanner;

public class Ex07SomaMatriz {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[][] matriz;
		System.out.println("Qual a quantidade de linhas: ");
		int linha = sc.nextInt();
		System.out.println("Qual a quantidade de colunas: ");
		int coluna = sc.nextInt();
		matriz = new int[linha][coluna];

		lerMatriz(matriz, sc);
		System.out.println("Soma da Matriz: " + somarMatriz(matriz));
		sc.close();
	}

	public static int[][] lerMatriz(int[][] mat, Scanner sc) {
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				System.out.print("[" + (i + 1)+"]["+ (j+1)+ "] Digite o número: ");
				mat[i][j] = sc.nextInt();
			}
		}
		return mat;
	}

	public static int somarMatriz(int[][] mat) {
		int somador = 0;
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				somador += mat[i][j];
			}
		}
		return somador;
	}

}
