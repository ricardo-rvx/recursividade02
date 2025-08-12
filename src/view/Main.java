package view;

import control.OpController;

public class Main {
	public static void main(String[] args) {
		OpController op = new OpController();
		int[] vetor = {6,7,1,4,8,10};
		int tamanho = vetor.length;
		int menor = vetor[tamanho - 1];
		menor = op.menorValor(vetor, tamanho, menor);
		System.out.println(menor);
	}
}
