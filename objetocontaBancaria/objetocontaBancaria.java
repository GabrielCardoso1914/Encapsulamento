package encapsulamento.objetocontaBancaria;

import java.util.Scanner;

import encapsulamento.contabancaria.contaBancaria;

public class objetocontaBancaria {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		contaBancaria conta = new contaBancaria(100000.0);
		System.out.println("Saldo inicial: " + conta.getSaldo());
		System.out.println("Digite o valor do primeiro depósito");
		double deposito1 = ler.nextDouble();
		conta.depositar(deposito1);
		System.out.println("Digite o valor do segundo depósito");
		double deposito2 = ler.nextDouble();
		conta.depositar(deposito2);
		System.out.println("Saldo após depósitos: " + conta.getSaldo());
		System.out.println("Digite o valor do saque");
		double saque1 = ler.nextDouble();
		conta.sacar(saque1);
		System.out.println("Saldo final: " + conta.getSaldo());
	}
}