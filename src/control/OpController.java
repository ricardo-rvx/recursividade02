package control;

public class OpController {
	
	public OpController() {
		super();
	}
	
	public int menorValor(int[] vetor, int tamanho, int menor) {
		if(tamanho == 0) { // Condição de parada definida quando o vetor está "nulo"
			return menor;
		}else {
			int valor = vetor[tamanho - 1];
			tamanho -= 1;
			if(menor > valor) {
				menor = valor;
			}
			return menorValor(vetor, tamanho, menor); //Retorno é dado com o tamanho do vetor reduzido em 1 elemento e o valor do menor valor atualizado caso a condição seja verdadeira
		}
	}
}
