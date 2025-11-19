package exercicios;

import java.util.Scanner;

public class Ex02MediaAlunos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Digite a quantidade de alunos: ");
		int qtd_alunos = sc.nextInt();
		
		for (int i = 0; i < qtd_alunos; i++) {
			sc.nextLine();
			System.out.println("Nome do aluno: ");
			String nome = sc.nextLine();
			System.out.println("Nota 1: ");
			float nota1 = sc.nextFloat();
			System.out.println("Nota 2: ");
			float nota2 = sc.nextFloat();

			float media = calcularMedia(nota1, nota2);
			verificarAprovacao(nome, media);
			
			sc.close();
		}

	}

	public static float calcularMedia(float nota1, float nota2) {
		return (nota1 + nota2) / 2;
	}

	public static void verificarAprovacao(String nome, float media) {
		if (media >= 7) {
			System.out.printf("%s foi aprovado com média %.2f%n", nome, media);
		} else {
			System.out.printf("%s foi reprovado com média %.2f%n", nome, media);
		}
	}
}
