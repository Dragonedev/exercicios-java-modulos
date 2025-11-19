package exercicios;

import java.util.Scanner;

public class Ex08TranspostaMatriz {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[][] matriz;

		System.out.println("Digite o número de linhas da Matriz: ");
		int linha = sc.nextInt();
		System.out.println("Digite o número de colunas da Matriz: ");
		int coluna = sc.nextInt();

		matriz = new int[linha][coluna];

		lerMatriz(matriz, sc);
		int[][] transposta = transformarMatriz(matriz, linha, coluna);
		exibirMatriz(matriz);
		exibirMatriz(transposta);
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

	public static int[][] transformarMatriz(int[][] mat, int linha, int coluna) {
		int[][] matrizTransposta = new int[coluna][linha];

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				matrizTransposta[j][i] = mat[i][j];
			}
		}
		return matrizTransposta;
	}

	public static void exibirMatriz(int[][] mat) {
		for (int i = 0; i < mat.length; i++) {
			System.out.println();
			for (int j = 0; j < mat[i].length; j++) {
				System.out.print("|"+mat[i][j]+"|");
			}
		}
		System.out.println();
	}

}
