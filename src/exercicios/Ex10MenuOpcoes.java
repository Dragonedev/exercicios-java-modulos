package exercicios;

import java.util.Scanner;

public class Ex10MenuOpcoes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int cod;
		do {
			cod = menu(sc);
			escolherOpcao(cod, sc);
		} while (cod != 5);
		sc.close();
	}

	public static int menu(Scanner sc) {
		System.out.println("<--- MENU --->");
		System.out.println("1- Somar dois números");
		System.out.println("2- Calcular média");
		System.out.println("3- Calcular fatorial");
		System.out.println("4- Calcular potência");
		System.out.println("5- Sair");
		System.out.print("Código: ");
		int codigo = sc.nextInt();
		return codigo;
	}

	public static void escolherOpcao(int opcao, Scanner sc) {
		switch (opcao) {
		case 1:
			somarNumeros(sc);
			break;
		case 2:
			calcularMedia(sc);
			break;
		case 3:
			calcularFatorial(sc);
			break;
		case 4:
			calcularPotencia(sc);
			break;
		case 5:
			System.out.println("Saindo...");
			break;
		default:
			System.out.println("Opção inválida");
		}
	}

	public static void somarNumeros(Scanner sc) {
		System.out.print("Digite um número: ");
		int n1 = sc.nextInt();

		System.out.print("Digite outro número: ");
		int n2 = sc.nextInt();

		int resultado = n1 + n2;
		System.out.println("Resultado: " + resultado);
		System.out.println();
	}

	public static void calcularMedia(Scanner sc) {
		System.out.println("Digite a quantidade de números: ");
		int qtd_numeros = sc.nextInt();
		double somador = 0, n;
		for (int i = 0; i < qtd_numeros; i++) {
			System.out.print("[" + (i + 1) + "] Digite o número: ");
			n = sc.nextDouble();
			somador += n;
		}
		double resultado = somador / (double) qtd_numeros;
		System.out.printf("Resultado: %.2f%n", resultado);
		System.out.println();
	}

	public static void calcularFatorial(Scanner sc) {
		System.out.println("Digite o número: ");
		int numero = sc.nextInt();
		if (numero < 0) {
			System.out.println("Número inválido para fatorial!");
			return;
		}
		int fat = 1;
		for (int i = 1; i <= numero; i++) {
			fat *= i;
		}
		System.out.println("Resultado: " + fat);
		System.out.println();
	}

	public static void calcularPotencia(Scanner sc) {
		System.out.println("Digite o número: ");
		double numero = sc.nextDouble();
		System.out.println("Digite a potencia: ");
		double potencia = sc.nextDouble();
		double resultado = Math.pow(numero, potencia);
		System.out.println("Resultado: " + resultado);
		System.out.println();
	}

}
